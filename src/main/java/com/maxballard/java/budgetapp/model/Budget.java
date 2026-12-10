package com.maxballard.java.budgetapp.model;
import jakarta.persistence.*;


@Entity
@Table(name="budgets")
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    @ManyToOne
    @JoinColumn(name="user_id", nullable = false)
    private User user;

    User getUser()          { return this.user; }
    void setUser(User user) { this.user = user; }
    Long getId()            { return this.id; }
    void setId(Long id)     { this.id = id; }
}
