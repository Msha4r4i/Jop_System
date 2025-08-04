package com.example.job_system.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "name must not be Empty")
    @Size(min = 5,message = "Length must be more than 4 characters.")
    @Pattern(regexp = "^[A-Za-z ]*$", message = "Name must contain only letters and spaces.")
    @Column(columnDefinition = "varchar(35) not null")
    private String name;

    @Email(message = "Must be a valid email format")
    @Column(columnDefinition = "varchar(40) not null",unique = true)
    private String email;

    @NotEmpty(message = "password must not be Empty")
    @Column(columnDefinition = "varchar(20) not null")
    private String password;


    @NotNull(message = "age must not be null")
    @Min(value = 22 ,message = "Must be more than 21")
    @Column(columnDefinition = "int not null")
    private Integer age;

    @NotNull(message = "role must not be null")
    @Pattern(regexp = "^(JOB_SEEKER|EMPLOYER)$", message = "Role must be either 'JOB_SEEKER' or 'EMPLOYER'.")
    @Column(columnDefinition = "varchar(20) not null")
    private String role;



}
