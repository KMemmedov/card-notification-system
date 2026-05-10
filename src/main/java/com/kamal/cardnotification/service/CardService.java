package com.kamal.cardnotification.service;

import com.kamal.cardnotification.dto.CardResponseDto;

public interface CardService {
    CardResponseDto getCardById(Long id);
    CardResponseDto createCard(CardResponseDto request);
}