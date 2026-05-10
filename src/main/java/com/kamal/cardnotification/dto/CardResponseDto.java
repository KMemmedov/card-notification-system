package com.kamal.cardnotification.dto;

import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CardResponseDto implements Serializable {

    private Long id;
    private String cardNumber;
    private Long customerId;
    private String cardType;
    private BigDecimal balance;
    private BigDecimal creditLimit;
    private String status;
    private LocalDate expiryDate;
}