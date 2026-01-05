package com.moneysack.sessionbeans;

import com.moneysack.entities.Record;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Stateless
public class RecordFacade extends AbstractFacade<Record> {
    @PersistenceContext(unitName = "MoneySackPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public RecordFacade() {
        super(Record.class);
    }
    
    public List<Record> findByUserAndDateRange(Integer userId, Date startDate, Date endDate) {
        TypedQuery<Record> query = em.createNamedQuery("Record.findByUserAndDateRange", Record.class);
        query.setParameter("userId", userId);
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        return query.getResultList();
    }
    
    public Object[] getMonthlySummary(Integer userId, int year, int month) {
        TypedQuery<Object[]> query = em.createNamedQuery("Record.getMonthlySummary", Object[].class);
        query.setParameter("userId", userId);
        query.setParameter("year", year);
        query.setParameter("month", month);
        return query.getResultList().toArray(new Object[0][0]);
    }
    
    public List<Object[]> getCategorySummary(Integer userId, Date startDate, Date endDate, String type) {
        TypedQuery<Object[]> query = em.createNamedQuery("Record.getCategorySummary", Object[].class);
        query.setParameter("userId", userId);
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);
        query.setParameter("type", type);
        return query.getResultList();
    }
    
    public BigDecimal getTotalIncome(Integer userId, Date startDate, Date endDate) {
        try {
            TypedQuery<BigDecimal> query = em.createQuery(
                "SELECT SUM(r.amount) FROM Record r WHERE r.user.userId = :userId AND r.recordType = 'INCOME' AND r.recordDate BETWEEN :startDate AND :endDate",
                BigDecimal.class
            );
            query.setParameter("userId", userId);
            query.setParameter("startDate", startDate);
            query.setParameter("endDate", endDate);
            BigDecimal result = query.getSingleResult();
            return result != null ? result : BigDecimal.ZERO;
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }
    
    public BigDecimal getTotalExpense(Integer userId, Date startDate, Date endDate) {
        try {
            TypedQuery<BigDecimal> query = em.createQuery(
                "SELECT SUM(r.amount) FROM Record r WHERE r.user.userId = :userId AND r.recordType = 'EXPENSE' AND r.recordDate BETWEEN :startDate AND :endDate",
                BigDecimal.class
            );
            query.setParameter("userId", userId);
            query.setParameter("startDate", startDate);
            query.setParameter("endDate", endDate);
            BigDecimal result = query.getSingleResult();
            return result != null ? result : BigDecimal.ZERO;
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }
}