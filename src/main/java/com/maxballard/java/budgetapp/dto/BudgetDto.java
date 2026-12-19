package com.maxballard.java.budgetapp.dto;
import com.maxballard.java.budgetapp.model.*;
import jakarta.validation.constraints.*;
import java.util.List;
import java.util.Collections;
import java.util.stream.*;

public record BudgetDto(
    @NotBlank String user,
    @NotBlank String name,
    List<BudgetLineDto> budgetLines
) {
    public BudgetDto(String user, String name) { this(user, name, Collections.emptyList()); }
    public BudgetDto(Budget budget) {
        this( budget.getUser().getUsername(),
              budget.getName(),
              budget.getItems()
                .stream().map(BudgetLineDto::new)
                .collect(Collectors.toList())
            );
    }

    public static BudgetDto fromEntity(Budget budget) { return new BudgetDto(budget); }
}
