package com.kamal.cardnotification.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "cards")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CardEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String cardNumber;

    @Column(nullable = false)
    private Long customerId;

    @Column(nullable = false)
    private String cardType; // DEBIT / CREDIT

    @Column(nullable = false)
    private BigDecimal balance;

    private BigDecimal creditLimit;

    @Column(nullable = false)
    private String status; // ACTIVE / BLOCKED

    @Column(nullable = false)
    private LocalDate expiryDate;
}