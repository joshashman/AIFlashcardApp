package com.josh.aitutor.controllers;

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

    @GetMapping("/mistake-deck")
    public ResponseEntity<Deck> getMistakeDeck(Authentication authentication){
        User user = userService.resolveUser(authentication);
        Deck mistakeDeck = statsService.getMistakeDeck(user.getId());
        return ResponseEntity.ok(mistakeDeck);
    }
}
