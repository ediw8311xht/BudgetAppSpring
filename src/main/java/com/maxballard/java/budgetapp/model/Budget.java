package com.maxballard.java.budgetapp.model;
import java.util.List;
import jakarta.persistence.*;


@Entity
@Table(name="budgets")
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    public  Long getId()        { return this.id; }
    public  void setId(Long id) { this.id = id; }

    
    @ManyToOne
    @JoinColumn(name="user_id", nullable = false)
    private User user;
    public  User getUser()          { return this.user; }
    public  void setUser(User user) { this.user = user; }

    @ElementCollection
    @OrderBy("amount ASC")
    private List<BudgetLine> items;
    public  List<BudgetLine> getItems()           { return this.items; }
    public  void setItems(List<BudgetLine> items) { this.items = items; }

    @Column(nullable = false, unique=true, updatable=false)
    private String name;
    public  String getName() { return this.name; }
    public  void   setName(String name) { this.name = name; }
}
