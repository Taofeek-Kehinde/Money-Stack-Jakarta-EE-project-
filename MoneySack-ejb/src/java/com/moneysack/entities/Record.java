package com.moneysack.entities;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "records")
@NamedQueries({
    @NamedQuery(name = "Record.findByUserAndDateRange", 
                query = "SELECT r FROM Record r WHERE r.user.userId = :userId AND r.recordDate BETWEEN :startDate AND :endDate ORDER BY r.recordDate DESC"),
    @NamedQuery(name = "Record.getMonthlySummary", 
                query = "SELECT r.recordType, SUM(r.amount) FROM Record r WHERE r.user.userId = :userId AND YEAR(r.recordDate) = :year AND MONTH(r.recordDate) = :month GROUP BY r.recordType"),
    @NamedQuery(name = "Record.getCategorySummary", 
                query = "SELECT r.category.categoryName, SUM(r.amount) FROM Record r WHERE r.user.userId = :userId AND r.recordDate BETWEEN :startDate AND :endDate AND r.recordType = :type GROUP BY r.category.categoryId ORDER BY SUM(r.amount) DESC")
})
public class Record implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "record_id")
    private Integer recordId;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne
    @JoinColumn(name = "account_id", nullable = false)
    private FinancialAccount account;
    
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
    
    @Column(name = "amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "record_type", nullable = false)
    private RecordType recordType;
    
    @Column(name = "description")
    private String description;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "record_date", nullable = false)
    private Date recordDate;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at")
    private Date createdAt;
    
    public enum RecordType {
        INCOME, EXPENSE, TRANSFER
    }
    
    @PrePersist
    protected void onCreate() {
        if (createdAt == null) createdAt = new Date();
        if (recordDate == null) recordDate = new Date();
    }
    
    // Getters and Setters
    public Integer getRecordId() { return recordId; }
    public void setRecordId(Integer recordId) { this.recordId = recordId; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public FinancialAccount getAccount() { return account; }
    public void setAccount(FinancialAccount account) { this.account = account; }
    
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    
    public RecordType getRecordType() { return recordType; }
    public void setRecordType(RecordType recordType) { this.recordType = recordType; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Date getRecordDate() { return recordDate; }
    public void setRecordDate(Date recordDate) { this.recordDate = recordDate; }
    
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}