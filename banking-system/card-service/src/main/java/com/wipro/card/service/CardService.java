package com.wipro.card.service;




import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.wipro.card.entity.Card;
import com.wipro.card.event.NotificationEvent;
import com.wipro.card.repository.CardRepository;

import java.util.UUID;

@Service
public class CardService {
    private final CardRepository cardRepository;
    private final RestTemplate restTemplate;

    public CardService(CardRepository cardRepository, RestTemplate restTemplate) {
        this.cardRepository = cardRepository;
        this.restTemplate = restTemplate;
    }

    @Transactional
    public Card issueCard(Card card) {
        card.setCardNumber(UUID.randomUUID().toString());
        card.setStatus("ACTIVE");
        Card savedCard = cardRepository.save(card);

        // Send notification
        NotificationEvent event = new NotificationEvent();
        event.setType("CARD_ISSUED");
        event.setAccountId(card.getAccountId());
        event.setDetails("Card issued: Type = " + card.getType() + ", Card Number = " + card.getCardNumber());
        event.setRecipientEmail("user@example.com");
        restTemplate.postForObject("http://localhost:8082/api/notifications", event, String.class);

        return savedCard;
    }

    @Transactional
    public Card blockCard(Long id) {
        Card card = cardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Card not found"));
        if (!card.getStatus().equals("ACTIVE")) {
            throw new RuntimeException("Card is not active");
        }
        card.setStatus("BLOCKED");
        Card blockedCard = cardRepository.save(card);

        // Send notification
        NotificationEvent event = new NotificationEvent();
        event.setType("CARD_BLOCKED");
        event.setAccountId(card.getAccountId());
        event.setDetails("Card blocked: Card Number = " + card.getCardNumber());
        event.setRecipientEmail("user@example.com");
        restTemplate.postForObject("http://localhost:8082/api/notifications", event, String.class);

        return blockedCard;
    }

    @Transactional
    public Card closeCard(Long id) {
        Card card = cardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Card not found"));
        if (!card.getStatus().equals("ACTIVE") && !card.getStatus().equals("BLOCKED")) {
            throw new RuntimeException("Card already closed or invalid");
        }
        card.setStatus("CLOSED");
        Card closedCard = cardRepository.save(card);

        // Send notification
        NotificationEvent event = new NotificationEvent();
        event.setType("CARD_CLOSED");
        event.setAccountId(card.getAccountId());
        event.setDetails("Card closed: Card Number = " + card.getCardNumber());
        event.setRecipientEmail("user@example.com");
        restTemplate.postForObject("http://localhost:8082/api/notifications", event, String.class);

        return closedCard;
    }
}