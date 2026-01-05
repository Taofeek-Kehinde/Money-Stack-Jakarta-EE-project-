package com.moneysack.sessionbeans;

import com.moneysack.entities.User;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
//import java.util.List;

@Stateless
public class UserFacade extends AbstractFacade<User> {
    @PersistenceContext(unitName = "MoneySackPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public UserFacade() {
        super(User.class);
    }
    
    public User findByUsername(String username) {
        try {
            TypedQuery<User> query = em.createNamedQuery("User.findByUsername", User.class);
            query.setParameter("username", username);
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
    
    public User findByEmail(String email) {
        try {
            TypedQuery<User> query = em.createNamedQuery("User.findByEmail", User.class);
            query.setParameter("email", email);
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
    
    public User registerUser(String username, String email, String passwordHash, String fullName) {
        if (findByUsername(username) != null) {
            throw new RuntimeException("Username already exists");
        }
        if (findByEmail(email) != null) {
            throw new RuntimeException("Email already exists");
        }
        
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPasswordHash(passwordHash);
        user.setFullName(fullName);
        
        create(user);
        return user;
    }
    
    public User login(String username, String passwordHash) {
        User user = findByUsername(username);
        if (user != null && user.getPasswordHash().equals(passwordHash)) {
            return user;
        }
        return null;
    }
}