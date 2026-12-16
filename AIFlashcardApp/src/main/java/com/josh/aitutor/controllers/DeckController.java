package com.josh.aitutor.controllers;

import com.josh.aitutor.models.Deck;
import com.josh.aitutor.models.User;
import com.josh.aitutor.services.DeckService;
import com.josh.aitutor.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

// Signals to call this method at HTTP endpoint and return JSON
@RestController
@RequestMapping("/api/decks")
public class DeckController {
    private final DeckService deckService;
    private final UserService userService;

    public DeckController(DeckService deckService, UserService userService){
        this.deckService = deckService;
        this.userService = userService;
    }

    @GetMapping("/study/{topic}")
    public ResponseEntity<Deck> getDeck(Authentication authentication, @PathVariable String topic){
        User user = userService.resolveUser(authentication);
        Deck deck = deckService.getDeckForTopic(user.getId(), topic);
        if (deck == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(deck);
    }

    @PostMapping("/generate")
    public ResponseEntity<Deck> postGeneratedDeck(Authentication authentication, @RequestParam String topic){
        User user = userService.resolveUser(authentication);
        Deck deckToStudy = deckService.generateDeckForTopic(user.getId(), topic);
        return ResponseEntity.ok(deckToStudy);
    }

}
