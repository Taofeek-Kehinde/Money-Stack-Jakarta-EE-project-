package com.moneysack.controllers;

import com.moneysack.dto.AnalyticsDTO;
import com.moneysack.sessionbeans.FinancialAccountFacade;
import com.moneysack.sessionbeans.RecordFacade;
import com.moneysack.utilities.JsonUtil;
import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Path("/analytics")
@Produces(MediaType.APPLICATION_JSON)
public class AnalyticsController {
    
    @EJB
    private RecordFacade recordFacade;
    
    @EJB
    private FinancialAccountFacade accountFacade;
    
    @GET
    @Path("/summary/{userId}")
    public Response getSummary(@PathParam("userId") Integer userId,
                               @QueryParam("startDate") String startDateStr,
                               @QueryParam("endDate") String endDateStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date startDate = startDateStr != null ? sdf.parse(startDateStr) : 
                            new Date(System.currentTimeMillis() - 30L * 24 * 60 * 60 * 1000);
            Date endDate = endDateStr != null ? sdf.parse(endDateStr) : new Date();
            
            BigDecimal totalIncome = recordFacade.getTotalIncome(userId, startDate, endDate);
            BigDecimal totalExpense = recordFacade.getTotalExpense(userId, startDate, endDate);
            BigDecimal totalBalance = accountFacade.getTotalBalance(userId);
            
            AnalyticsDTO analytics = new AnalyticsDTO();
            analytics.setTotalIncome(totalIncome);
            analytics.setTotalExpense(totalExpense);
            analytics.setBalance(totalBalance);
            
            // Get category summary
            List<Object[]> categoryData = recordFacade.getCategorySummary(userId, startDate, endDate, "EXPENSE");
            List<AnalyticsDTO.CategorySummary> categorySummary = new ArrayList<>();
            
            for (Object[] data : categoryData) {
                categorySummary.add(new AnalyticsDTO.CategorySummary(
                    (String) data[0],
                    (BigDecimal) data[1],
                    "#3498db" // Default color
                ));
            }
            analytics.setCategorySummary(categorySummary);
            
            // Get monthly summary (last 6 months)
            Calendar cal = Calendar.getInstance();
            cal.setTime(endDate);
            List<AnalyticsDTO.MonthlySummary> monthlySummary = new ArrayList<>();
            
            for (int i = 0; i < 6; i++) {
                int year = cal.get(Calendar.YEAR);
                int month = cal.get(Calendar.MONTH) + 1;
                
                // Get monthly income/expense
                BigDecimal monthlyIncome = recordFacade.getTotalIncome(userId, 
                    getFirstDayOfMonth(year, month), getLastDayOfMonth(year, month));
                BigDecimal monthlyExpense = recordFacade.getTotalExpense(userId,
                    getFirstDayOfMonth(year, month), getLastDayOfMonth(year, month));
                
                String monthStr = String.format("%04d-%02d", year, month);
                monthlySummary.add(new AnalyticsDTO.MonthlySummary(monthStr, monthlyIncome, monthlyExpense));
                
                cal.add(Calendar.MONTH, -1);
            }
            
            analytics.setMonthlySummary(monthlySummary);
            
            return Response.ok(JsonUtil.toJson(analytics)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(JsonUtil.toJson(JsonUtil.createErrorResponse(e.getMessage())))
                    .build();
        }
    }
    
    private Date getFirstDayOfMonth(int year, int month) {
        Calendar cal = Calendar.getInstance();
        cal.set(year, month - 1, 1);
        return cal.getTime();
    }
    
    private Date getLastDayOfMonth(int year, int month) {
        Calendar cal = Calendar.getInstance();
        cal.set(year, month - 1, 1);
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
        return cal.getTime();
    }
}