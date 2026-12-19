package com.maxballard.java.budgetapp.model;
import jakarta.persistence.*;

@Embeddable
public class BudgetLine {
    @Column(nullable = false)
    private String category;
    public  String   getCategory()                { return this.category; }
    public  void     setCategory(String category) { this.category = category; }

    @Column(nullable = false)
    private String name;
    public  String getName()            { return this.name; }
    public  void   setName(String name) { this.name = name; }

    @Column(nullable = false)
    private Double amount; 
    public  Double getAmount()             { return this.amount; }
    public  void   setAmount(Double value) { this.amount = value; }

    /* ---------- other ---------- */
    public boolean isIncome() { return this.amount > 0; }
}
