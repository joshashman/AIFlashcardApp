package com.josh.aitutor.controllers;

import com.josh.aitutor.dtos.MistakeGraduationDTO;
import com.josh.aitutor.dtos.SessionCompletionDTO;
import com.josh.aitutor.models.User;
import com.josh.aitutor.services.StudySessionService;
import com.josh.aitutor.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sessions")
public class StudySessionController {

    private final StudySessionService studySessionService;
    private final UserService userService;

    public StudySessionController(StudySessionService studySessionService, UserService userService) {
        this.studySessionService = studySessionService;
        this.userService = userService;
    }

    @PostMapping("/complete")
    public ResponseEntity<Void> postCompletedSession(Authentication authentication, @RequestBody SessionCompletionDTO dto){
        User user = userService.resolveUser(authentication);
        studySessionService.completedStudySession(user.getId(), dto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/graduate-mistakes")
    public ResponseEntity<Void> postGraduatedMistakes(Authentication authentication, @RequestBody MistakeGraduationDTO dto){
        User user = userService.resolveUser(authentication);
        studySessionService.removeCorrectedMistakes(user.getId(), dto);
        return ResponseEntity.ok().build();
    }
}