package com.charter.example.shopping.rewards.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Entity representing a customer's purchase transaction")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique identifier of the transaction", example = "101", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotNull(message = "Amount is required")
    @Min(value = 1, message = "Amount must be at least 1")
    @Schema(description = "Transaction amount in USD", example = "120.50", required = true)
    private double amount;

    @Temporal(TemporalType.TIMESTAMP)
    @Schema(description = "Date and time when the transaction occurred", example = "2025-07-21T14:30:00Z")
    private Date transactionDate;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    @Schema(description = "The customer who made the transaction", hidden = true)
    private Customer customer;
}
