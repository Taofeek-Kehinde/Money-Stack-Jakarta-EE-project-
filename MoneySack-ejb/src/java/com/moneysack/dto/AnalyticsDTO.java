package com.moneysack.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class AnalyticsDTO implements Serializable {
    private BigDecimal totalIncome;
    private BigDecimal totalExpense;
    private BigDecimal balance;
    private List<CategorySummary> categorySummary;
    private List<MonthlySummary> monthlySummary;
    
    public AnalyticsDTO() {}
    
    // Getters and Setters
    public BigDecimal getTotalIncome() { return totalIncome; }
    public void setTotalIncome(BigDecimal totalIncome) { this.totalIncome = totalIncome; }
    
    public BigDecimal getTotalExpense() { return totalExpense; }
    public void setTotalExpense(BigDecimal totalExpense) { this.totalExpense = totalExpense; }
    
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
    
    public List<CategorySummary> getCategorySummary() { return categorySummary; }
    public void setCategorySummary(List<CategorySummary> categorySummary) { this.categorySummary = categorySummary; }
    
    public List<MonthlySummary> getMonthlySummary() { return monthlySummary; }
    public void setMonthlySummary(List<MonthlySummary> monthlySummary) { this.monthlySummary = monthlySummary; }
    
    public static class CategorySummary {
        private String categoryName;
        private BigDecimal amount;
        private String color;
        
        public CategorySummary(String categoryName, BigDecimal amount, String color) {
            this.categoryName = categoryName;
            this.amount = amount;
            this.color = color;
        }
        
        // Getters and Setters
        public String getCategoryName() { return categoryName; }
        public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
        
        public BigDecimal getAmount() { return amount; }
        public void setAmount(BigDecimal amount) { this.amount = amount; }
        
        public String getColor() { return color; }
        public void setColor(String color) { this.color = color; }
    }
    
    public static class MonthlySummary {
        private String month;
        private BigDecimal income;
        private BigDecimal expense;
        
        public MonthlySummary(String month, BigDecimal income, BigDecimal expense) {
            this.month = month;
            this.income = income;
            this.expense = expense;
        }
        
        // Getters and Setters
        public String getMonth() { return month; }
        public void setMonth(String month) { this.month = month; }
        
        public BigDecimal getIncome() { return income; }
        public void setIncome(BigDecimal income) { this.income = income; }
        
        public BigDecimal getExpense() { return expense; }
        public void setExpense(BigDecimal expense) { this.expense = expense; }
    }
}