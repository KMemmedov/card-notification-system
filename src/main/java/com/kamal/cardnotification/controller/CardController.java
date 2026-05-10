package com.kamal.cardnotification.controller;

import com.kamal.cardnotification.dto.CardResponseDto;
import com.kamal.cardnotification.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    @GetMapping("/{id}")
    public CardResponseDto getCard(@PathVariable Long id) {
        return cardService.getCardById(id);
    }

    @PostMapping
    public CardResponseDto createCard(@RequestBody CardResponseDto request) {
        return cardService.createCard(request);
    }
}