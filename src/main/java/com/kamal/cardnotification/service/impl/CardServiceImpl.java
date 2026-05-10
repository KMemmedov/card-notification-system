package com.kamal.cardnotification.service.impl;

import com.kamal.cardnotification.dto.CardResponseDto;
import com.kamal.cardnotification.entity.CardEntity;
import com.kamal.cardnotification.producer.CardProducer;
import com.kamal.cardnotification.repository.CardRepository;
import com.kamal.cardnotification.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;



@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {

    private final CardRepository cardRepository;
    private final CardProducer cardProducer;
    @Override
    @Cacheable(value = "cards", key = "#id")
    public CardResponseDto getCardById(Long id) {

        System.out.println("DB-yə getdi...");

        CardEntity card = cardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Card not found"));

        return CardResponseDto.builder()
                .id(card.getId())
                .cardNumber(card.getCardNumber())
                .customerId(card.getCustomerId())
                .cardType(card.getCardType())
                .balance(card.getBalance())
                .creditLimit(card.getCreditLimit())
                .status(card.getStatus())
                .expiryDate(card.getExpiryDate())
                .build();
    }

    @Override
    public CardResponseDto createCard(CardResponseDto request) {
        CardEntity card = CardEntity.builder()
                .cardNumber(request.getCardNumber())
                .customerId(request.getCustomerId())
                .cardType(request.getCardType())
                .balance(request.getBalance())
                .creditLimit(request.getCreditLimit())
                .status(request.getStatus())
                .expiryDate(request.getExpiryDate())
                .build();

        CardEntity saved = cardRepository.save(card);
        cardProducer.sendMessage("Card created: " + saved.getCardNumber());
        return CardResponseDto.builder()
                .id(saved.getId())
                .cardNumber(saved.getCardNumber())
                .customerId(saved.getCustomerId())
                .cardType(saved.getCardType())
                .balance(saved.getBalance())
                .creditLimit(saved.getCreditLimit())
                .status(saved.getStatus())
                .expiryDate(saved.getExpiryDate())
                .build();
    }
}