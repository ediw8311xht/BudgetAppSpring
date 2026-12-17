package com.maxballard.java.budgetapp.model;
import jakarta.persistence.*;

@Entity
@Table(name="budgetlines")
public class BudgetLine {
    public enum Category {
        FOOD,        BILLS,     CHARITY,
        HEALTH,      CLOTHING,  DEPENDENTS,
        UTILITIES,   EDUCATION, PERSONAL,
        INVESTMENTS,

        INCOME,

        MISC,

    };

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    public  Long getId()        { return this.id; }
    public  void setId(Long id) { this.id = id; }

    @ManyToOne
    @JoinColumn(name="budget_id", nullable = false) // refers to property in associated object
    private Budget budget;
    public  Budget getBudget()              { return this.budget; }
    public  void   setBudget(Budget budget) { this.budget = budget; }

    @Enumerated(EnumType.ORDINAL)
    private Category category;
    public  Category getCategory()                  { return this.category; }
    public  void     setCategory(Category category) { this.category = category; }

    @Column(nullable = false)
    private String name;
    public  String getName()            { return this.name; }
    public  void   setName(String name) { this.name = name; }

    @Column(nullable = false)
    private Double amount; 
    public  Double getAmount()             { return this.amount; }
    public  void   setAmount(Double value) { this.amount = value; }


}
