package com.josh.aitutor.services;

import com.josh.aitutor.dtos.TopicSummaryDTO;
import com.josh.aitutor.models.Deck;
import com.josh.aitutor.models.User;
import com.josh.aitutor.repositories.DeckRepository;
import com.josh.aitutor.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DashboardService {

    private final DeckRepository deckRepository;
    private final UserRepository userRepository;
    private final UserService userService;

    // DI constructor
    public DashboardService(DeckRepository deckRepository, UserRepository userRepository, UserService userService) {
        this.deckRepository = deckRepository;
        this.userRepository = userRepository;
        this.userService = userService;
    }

    public TopicSummaryDTO getTopicSummary(Long userId, String topic){
        User user = userRepository.findById(userId).orElseThrow();

        int totalDecks = (int) deckRepository.count();

        int studiedCount = 0;
        for (Deck deck : user.getStudiedDecks()){
            if (deck.getTopic().equals(topic)){
                studiedCount++;
            }
        }

        int decksLeftToStudy = totalDecks - studiedCount;

        return new TopicSummaryDTO(topic, totalDecks, decksLeftToStudy);
    }

    public List<TopicSummaryDTO> getTopicSummaries(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        List<Deck> allDecks = deckRepository.findAll();
        Set<Deck> studiedDecks = userService.getStudiedDecks(userId);

        Map<String, Integer> totalByTopic = new LinkedHashMap<>();
        for (Deck deck : allDecks) {
            String topic = deck.getTopic();
            if (topic != null && !topic.isBlank()) {
                totalByTopic.merge(topic, 1, Integer::sum);
            }
        }

        Map<String, Integer> studiedByTopic = new HashMap<>();
        if (studiedDecks != null) {
            for (Deck studied : studiedDecks) {
                String topic = studied.getTopic();
                if (topic != null && !topic.isBlank()) {
                    studiedByTopic.merge(topic, 1, Integer::sum);
                }
            }
        }

        List<TopicSummaryDTO> result = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : totalByTopic.entrySet()) {
            String topic = entry.getKey();
            int total = entry.getValue();
            int studied = studiedByTopic.getOrDefault(topic, 0);
            int leftToStudy = Math.max(0, total - studied);
            result.add(new TopicSummaryDTO(topic, total, leftToStudy));
        }

        return result;
    }
}
