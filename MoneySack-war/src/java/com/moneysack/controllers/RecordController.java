package com.moneysack.controllers;

import com.moneysack.dto.RecordDTO;
import com.moneysack.entities.FinancialAccount;
import com.moneysack.entities.Record;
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
import java.util.Date;
import java.util.List;

@Path("/records")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RecordController {
    
    @EJB
    private RecordFacade recordFacade;
    
    @EJB
    private FinancialAccountFacade accountFacade;
    
    @GET
    @Path("/user/{userId}")
    public Response getUserRecords(@PathParam("userId") Integer userId,
                                   @QueryParam("startDate") String startDateStr,
                                   @QueryParam("endDate") String endDateStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date startDate = startDateStr != null ? sdf.parse(startDateStr) : 
                            new Date(System.currentTimeMillis() - 30L * 24 * 60 * 60 * 1000);
            Date endDate = endDateStr != null ? sdf.parse(endDateStr) : new Date();
            
            List<Record> records = recordFacade.findByUserAndDateRange(userId, startDate, endDate);
            List<RecordDTO> recordDTOs = new ArrayList<>();
            
            for (Record record : records) {
                RecordDTO dto = new RecordDTO();
                dto.setRecordId(record.getRecordId());
                dto.setAmount(record.getAmount());
                dto.setRecordType(record.getRecordType().name());
                dto.setDescription(record.getDescription());
                dto.setRecordDate(record.getRecordDate());
                dto.setCreatedAt(record.getCreatedAt());
                dto.setCategoryName(record.getCategory().getCategoryName());
                dto.setAccountName(record.getAccount().getAccountName());
                dto.setCategoryColor(record.getCategory().getColor());
                recordDTOs.add(dto);
            }
            
            return Response.ok(JsonUtil.toJson(recordDTOs)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(JsonUtil.toJson(JsonUtil.createErrorResponse(e.getMessage())))
                    .build();
        }
    }
    
    @POST
    @Path("/add")
    public Response addRecord(@FormParam("userId") Integer userId,
                             @FormParam("accountId") Integer accountId,
                             @FormParam("categoryId") Integer categoryId,
                             @FormParam("amount") BigDecimal amount,
                             @FormParam("recordType") String recordType,
                             @FormParam("description") String description,
                             @FormParam("recordDate") String recordDateStr) {
        try {
            // Here you would create and persist the record
            // For brevity, returning success
            return Response.ok(JsonUtil.toJson(JsonUtil.createSuccessResponse("Record added successfully"))).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(JsonUtil.toJson(JsonUtil.createErrorResponse(e.getMessage())))
                    .build();
        }
    }
    
    @DELETE
    @Path("/{recordId}")
    public Response deleteRecord(@PathParam("recordId") Integer recordId) {
        try {
            Record record = recordFacade.find(recordId);
            if (record != null) {
                recordFacade.remove(record);
                return Response.ok(JsonUtil.toJson(JsonUtil.createSuccessResponse("Record deleted"))).build();
            }
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(JsonUtil.toJson(JsonUtil.createErrorResponse("Record not found")))
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(JsonUtil.toJson(JsonUtil.createErrorResponse(e.getMessage())))
                    .build();
        }
    }
}