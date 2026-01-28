package org.techhub.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Transaction {

    @Id
    @GeneratedValue
    private Long id;

    private Long fromWallet;
    private Long toWallet;

    private Double amount;

    private String type;
    private String status;

    @Column(unique = true)
    private String idempotencyKey;

    private LocalDateTime createdAt;
}
