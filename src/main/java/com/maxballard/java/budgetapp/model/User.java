package com.maxballard.java.budgetapp.model;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, updatable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @OneToMany(mappedBy="user")
    private List<Budget> budgets;

    String getPassword()                { return this.password; }
    void   setPassword(String password) { this.password = password; }
    String getUsername()                { return this.username; }
    void   setUsername(String username) { this.username = username; }
    Long   getId()                      { return this.id; }
    void   setId(Long id)               { this.id = id; }
}
