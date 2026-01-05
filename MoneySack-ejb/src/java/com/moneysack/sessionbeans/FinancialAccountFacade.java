package com.moneysack.sessionbeans;

import com.moneysack.entities.FinancialAccount;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.math.BigDecimal;
import java.util.List;

@Stateless
public class FinancialAccountFacade extends AbstractFacade<FinancialAccount> {
    @PersistenceContext(unitName = "MoneySackPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public FinancialAccountFacade() {
        super(FinancialAccount.class);
    }
    
    public List<FinancialAccount> findByUserId(Integer userId) {
        TypedQuery<FinancialAccount> query = em.createNamedQuery("FinancialAccount.findByUser", FinancialAccount.class);
        query.setParameter("userId", userId);
        return query.getResultList();
    }
    
    public BigDecimal getTotalBalance(Integer userId) {
        try {
            TypedQuery<BigDecimal> query = em.createNamedQuery("FinancialAccount.getTotalBalance", BigDecimal.class);
            query.setParameter("userId", userId);
            BigDecimal result = query.getSingleResult();
            return result != null ? result : BigDecimal.ZERO;
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }
}