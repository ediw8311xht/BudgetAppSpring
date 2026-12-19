package com.maxballard.java.budgetapp.dto;
import com.maxballard.java.budgetapp.model.*;
import jakarta.validation.constraints.*;
import java.util.List;
import java.util.Collections;
import java.util.stream.*;
import java.security.Principal;

public record UserProfileDto(String username, List<BudgetPreviewDto> budgets, boolean currentUser)  {

    public UserProfileDto(String username, List<BudgetPreviewDto> budgets, boolean currentUser) {
        this.username = username;
        this.budgets = budgets == null ? Collections.emptyList() : budgets;
        this.currentUser = currentUser;
    }

    public UserProfileDto(User user, Principal p) {
        this(
            user.getUsername(),
            user.getBudgets()
                .stream().map(BudgetPreviewDto::new)
                .collect(Collectors.toList()),
            user.matchesPrincipal(p)
        );
    }
    public UserProfileDto(User user)
    { this(user, null); }

    public static UserProfileDto fromEntity(User user)
    { return new UserProfileDto(user, null); }
}
