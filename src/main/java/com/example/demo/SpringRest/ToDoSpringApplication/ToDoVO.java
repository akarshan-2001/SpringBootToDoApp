package com.example.demo.SpringRest.ToDoSpringApplication;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Entity
public class ToDoVO {
    @Id
    @GeneratedValue
    private Long id;

    @NotBlank
    @NotNull
    @Size(min = 3, max = 100, message = "Title must be between 3 and 100 characters")
    @Pattern(
            regexp = "^[A-Za-z0-9 .,'!?-]+$",
            message = "Title can contain letters, numbers, spaces, and basic punctuation only"
    )
    public String tittle;

    public boolean isComplete;
    public LocalDate createdDate;

    @Email
    @Size(max = 120, message = "Email must be at most 120 characters")
    public String email;

    // Numeric field so @Min and @Max can be shown on this entity.
    @Min(value = 1, message = "Priority must be at least 1")
    @Max(value = 5, message = "Priority must be at most 5")
    public Integer priority;


}
