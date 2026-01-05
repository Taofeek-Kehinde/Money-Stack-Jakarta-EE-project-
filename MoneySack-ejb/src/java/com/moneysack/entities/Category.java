package com.moneysack.entities;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "categories")
@NamedQueries({
    @NamedQuery(name = "Category.findByUserAndType", 
                query = "SELECT c FROM Category c WHERE c.user.userId = :userId AND c.categoryType = :type ORDER BY c.categoryName"),
    @NamedQuery(name = "Category.findByUser", 
                query = "SELECT c FROM Category c WHERE c.user.userId = :userId ORDER BY c.categoryType, c.categoryName")
})
public class Category implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private Integer categoryId;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(name = "category_name", nullable = false)
    private String categoryName;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "category_type", nullable = false)
    private CategoryType categoryType;
    
    @ManyToOne
    @JoinColumn(name = "parent_category_id")
    private Category parentCategory;
    
    @Column(name = "color")
    private String color;
    
    @Column(name = "icon")
    private String icon;
    
    @OneToMany(mappedBy = "parentCategory")
    private List<Category> subCategories;
    
    public enum CategoryType {
        INCOME, EXPENSE
    }
    
    // Getters and Setters
    public Integer getCategoryId() { return categoryId; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    
    public CategoryType getCategoryType() { return categoryType; }
    public void setCategoryType(CategoryType categoryType) { this.categoryType = categoryType; }
    
    public Category getParentCategory() { return parentCategory; }
    public void setParentCategory(Category parentCategory) { this.parentCategory = parentCategory; }
    
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    
    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }
}
