package com.maxballard.java.budgetapp.dto;
import com.maxballard.java.budgetapp.model.*;
import jakarta.validation.constraints.*;
import java.util.List;
import java.util.Collections;
import java.util.stream.*;

public record UserProfileDto(String username, List<BudgetPreviewDto> budgets)  {

    public UserProfileDto(String username, List<BudgetPreviewDto> budgets) {
        this.username = username;
        this.budgets = budgets == null ? Collections.emptyList() : budgets;
    }

    public UserProfileDto(User user) {
        this(user.getUsername(),
             user.getBudgets()
                 .stream().map(BudgetPreviewDto::new)
                 .collect(Collectors.toList())
            );
    }

    public static UserProfileDto fromEntity(User user)
    { return new UserProfileDto(user); }
}
