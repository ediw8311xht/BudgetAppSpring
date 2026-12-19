package com.maxballard.java.budgetapp.model;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

// super sick no need to implement, spring does that for me
// https://docs.spring.io/spring-data/jpa/reference/repositories/query-methods-details.html
public interface BudgetRepository extends JpaRepository<Budget, Long> {
    public List<Budget>     findByUser(User user);
    public List<Budget>     findByName(String name);

    public Optional<Budget> findByUserAndName(User user, String name);
    public Optional<Budget> findByUserUsernameAndName(String username, String name);
    // public Optional<Budget> findByUserAndName(User user, String name);

    public boolean  existsByUserAndName(User user, String name);
    public boolean  existsByUserUsernameAndName(String username, String name);
}
