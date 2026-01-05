package com.moneysack.sessionbeans;

import com.moneysack.entities.Category;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

@Stateless
public class CategoryFacade extends AbstractFacade<Category> {
    @PersistenceContext(unitName = "MoneySackPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public CategoryFacade() {
        super(Category.class);
    }
    
    public List<Category> findByUserAndType(Integer userId, String type) {
        TypedQuery<Category> query = em.createNamedQuery("Category.findByUserAndType", Category.class);
        query.setParameter("userId", userId);
        query.setParameter("type", type);
        return query.getResultList();
    }
    
    public List<Category> findByUserId(Integer userId) {
        TypedQuery<Category> query = em.createNamedQuery("Category.findByUser", Category.class);
        query.setParameter("userId", userId);
        return query.getResultList();
    }
}