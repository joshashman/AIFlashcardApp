package com.josh.aitutor.controllers;

import com.josh.aitutor.dtos.DeckResponseDTO;
import com.josh.aitutor.dtos.FlashcardDTO;
import com.josh.aitutor.dtos.StatsDTO;
import com.josh.aitutor.models.Deck;
import com.josh.aitutor.models.User;
import com.josh.aitutor.services.StatsService;
import com.josh.aitutor.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    private final StatsService statsService;
    private final UserService userService;

    // DI controller
    public StatsController(StatsService statsService, UserService userService){
        this.statsService = statsService;
        this. userService = userService;
    }

    @GetMapping("/summary")
    public ResponseEntity<StatsDTO> getUserStats(Authentication authentication) {
        User user = userService.resolveUser(authentication);
        StatsDTO stats = statsService.getUserStats(user.getId());

        // return the dto as a 200 ok JSON response
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/mistakes")
    public ResponseEntity<DeckResponseDTO> getMistakeDeck(Authentication authentication) {
        User user = userService.resolveUser(authentication);
        Deck mistakeDeck = statsService.getMistakeDeck(user.getId());

        if (mistakeDeck == null || mistakeDeck.getFlashcardList() == null) {
            return ResponseEntity.ok(new DeckResponseDTO(0L, "Mistake Review", 0, List.of()));
        }

        List<FlashcardDTO> cardDTOs = mistakeDeck.getFlashcardList().stream()
                .map(card -> new FlashcardDTO(
                        card.getId(),
                        card.getSwedishWord(),
                        card.getEnglishWord(),
                        card.getSampleSentence()
                ))
                .toList();

        DeckResponseDTO response = new DeckResponseDTO(
                mistakeDeck.getId() != null ? mistakeDeck.getId() : 0L,
                mistakeDeck.getTopic() != null ? mistakeDeck.getTopic() : "Mistake Review",
                cardDTOs.size(),
                cardDTOs
        );

        return ResponseEntity.ok(response);
    }
}
