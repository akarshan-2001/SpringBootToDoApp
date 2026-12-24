package com.example.demo.SpringRest.ToDoSpringApplication;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
    public String tittle;

    public boolean isComplete;
    public LocalDate createdDate;

    @Email
    public String email;


}
