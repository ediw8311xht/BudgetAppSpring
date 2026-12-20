package com.maxballard.java.budgetapp.model;
import jakarta.persistence.*;
import java.util.Objects;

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
    public boolean isIncome()  { return this.amount >= 0; }
    public boolean isExpense() { return this.amount <  0; }

    /* ---------- equals ---------- */
    /* https://www.baeldung.com/java-equals-hashcode-contracts */
    /* allows .remove() without messing up hibernate */
    @Override
    public boolean equals(Object object) {
        if (this == object)                         return true;
        else if (!(object instanceof BudgetLine b)) return false;
        else
            return this.category.equals(b.category)
                   && this.name.equals(b.name)
                   && this.amount.equals(b.amount);
    }

    /* necessary, prevent messing up hibernate */
    @Override
    public int hashCode() { return Objects.hash(this.category, this.name, this.amount); }
           
    /* ---------- constructors ---------- */
    public BudgetLine() {}

    public BudgetLine(String category, String name, Double amount) {
        this.category = category;
        this.name = name;
        this.amount = amount;
    }
}
