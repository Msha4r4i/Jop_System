package com.example.job_system.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class JobPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "title must not be Empty")
    @Size(min = 5 , message = "Length must be more than 4 characters. ")
    @Column(columnDefinition = "varchar(40) not null")
    private String title;

    @NotEmpty(message = "description must not be Empty")
    @Column(columnDefinition = "varchar(100) not null")
    private String description;

    @NotEmpty(message = "location must not be Empty")
    @Column(columnDefinition = "varchar(40) not null")
    private String location;

    @NotNull(message = "salary must not be null")
    @PositiveOrZero(message = "salary must be a non-negative number.")
    @Column(columnDefinition = "double not null")
    private Double salary;

    @NotNull(message = "postingDate must not be null")
    private LocalDate postingDate;


}
