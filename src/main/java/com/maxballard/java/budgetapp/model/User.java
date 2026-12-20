package com.maxballard.java.budgetapp.model;
import jakarta.persistence.*;
import java.util.List;
import java.security.Principal;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    public  Long getId()        { return this.id; }
    public  void setId(Long id) { this.id = id; }

    @Column(nullable = false, unique = true, updatable = false)
    private String username;
    public  String getUsername()                { return this.username; }
    public  void   setUsername(String username) { this.username = username; }

    @Column(nullable = false)
    private String password;
    public  String getPassword()                { return this.password; }
    public  void   setPassword(String password) { this.password = password; }


    @OneToMany(mappedBy="user") // refers to property in associated object
    private List<Budget> budgets;
    public  List<Budget>  getBudgets()                     { return this.budgets; }
    public  void          setBudgets(List<Budget> budgets) { this.budgets = budgets; }


    /* extra */
    public boolean matchesPrincipal(Principal p) {
        return p != null && p.getName().equals(this.getUsername());
    }

    public void addItem(Budget budget) {
        this.budgets.add(budget);
        budget.setUser(this);
    }

    public void removeItem(Budget budget) {
        this.budgets.remove(budget);
        budget.setUser(null);
    }
}
