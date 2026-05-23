package com.office.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "workers")
@Getter @Setter @NoArgsConstructor
public class Worker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @NotBlank
    @Column(nullable = false)
    private String position;

    @PositiveOrZero
    @Column(nullable = false)
    private double salary;

    @PositiveOrZero
    @Column(nullable = false)
    private double bonus;   

    @NotBlank
    @Column(nullable = false)
    private String type;    

    public double calcSalary() {
        return salary + bonus;
    }
}
