package com.office.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "documents")
@Getter @Setter @NoArgsConstructor
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String title;

    @NotBlank
    private String author;

    @Column(name = "created_at", nullable = false)
    private LocalDate createdAt = LocalDate.now();

    /** "REPORT" or "CONTRACT" */
    @NotBlank
    private String type;

    /** Report-only */
    @Positive
    private Integer pages;

    /** Contract-only */
    @PositiveOrZero
    private Double amount;
}
