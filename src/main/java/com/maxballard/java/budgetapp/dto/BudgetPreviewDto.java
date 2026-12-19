package com.maxballard.java.budgetapp.dto;
import com.maxballard.java.budgetapp.model.*;
import jakarta.validation.constraints.*;

public record BudgetPreviewDto(
    @NotBlank String user,
    @NotBlank String name
) {
    public BudgetPreviewDto(Budget budget) { this(budget.getUser().getUsername(), budget.getName()); }

    public static BudgetPreviewDto fromEntity(Budget budget)
    { return new BudgetPreviewDto(budget.getUser().getUsername(), budget.getName()); }
}
