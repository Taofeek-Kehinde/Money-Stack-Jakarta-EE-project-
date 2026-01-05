package com.moneysack.entities;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "financial_accounts")
@NamedQueries({
    @NamedQuery(name = "FinancialAccount.findByUser", 
                query = "SELECT a FROM FinancialAccount a WHERE a.user.userId = :userId ORDER BY a.accountName"),
    @NamedQuery(name = "FinancialAccount.getTotalBalance", 
                query = "SELECT SUM(a.currentBalance) FROM FinancialAccount a WHERE a.user.userId = :userId")
})
public class FinancialAccount implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "account_id")
    private Integer accountId;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(name = "account_name", nullable = false)
    private String accountName;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", nullable = false)
    private AccountType accountType;
    
    @Column(name = "initial_balance", precision = 15, scale = 2)
    private BigDecimal initialBalance;
    
    @Column(name = "current_balance", precision = 15, scale = 2)
    private BigDecimal currentBalance;
    
    @Column(name = "currency", length = 10)
    private String currency;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at")
    private Date createdAt;
    
    @OneToMany(mappedBy = "account")
    private List<Record> records;
    
    public enum AccountType {
        CASH, BANK, CREDIT_CARD, INVESTMENT, SAVINGS, OTHER
    }
    
    @PrePersist
    protected void onCreate() {
        if (createdAt == null) createdAt = new Date();
        if (currentBalance == null) currentBalance = initialBalance != null ? initialBalance : BigDecimal.ZERO;
        if (currency == null) currency = "USD";
    }
    
    // Getters and Setters
    public Integer getAccountId() { return accountId; }
    public void setAccountId(Integer accountId) { this.accountId = accountId; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public String getAccountName() { return accountName; }
    public void setAccountName(String accountName) { this.accountName = accountName; }
    
    public AccountType getAccountType() { return accountType; }
    public void setAccountType(AccountType accountType) { this.accountType = accountType; }
    
    public BigDecimal getInitialBalance() { return initialBalance; }
    public void setInitialBalance(BigDecimal initialBalance) { this.initialBalance = initialBalance; }
    
    public BigDecimal getCurrentBalance() { return currentBalance; }
    public void setCurrentBalance(BigDecimal currentBalance) { this.currentBalance = currentBalance; }
    
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}