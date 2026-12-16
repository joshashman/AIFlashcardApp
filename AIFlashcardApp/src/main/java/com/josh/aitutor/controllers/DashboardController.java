package com.josh.aitutor.controllers;

import com.josh.aitutor.dtos.TopicSummaryDTO;
import com.josh.aitutor.models.User;
import com.josh.aitutor.services.DashboardService;
import com.josh.aitutor.services.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;
    private final UserService userService;

    public DashboardController(DashboardService dashboardService, UserService userService) {
        this.dashboardService = dashboardService;
        this.userService = userService;
    }

    @GetMapping("/topics")
    public List<TopicSummaryDTO> getTopics(Authentication authentication) {
        User user = userService.resolveUser(authentication);
        return dashboardService.getTopicSummaries(user.getId());
    }
}
