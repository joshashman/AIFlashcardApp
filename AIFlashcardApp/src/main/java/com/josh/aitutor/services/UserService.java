package com.josh.aitutor.services;

import com.josh.aitutor.models.User;
import com.josh.aitutor.models.Deck;
import com.josh.aitutor.repositories.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Set;

@Service
public class UserService {

    private final UserRepository userRepository;

    // DI constructor
    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User registerUser(String email){
        User newUser = new User(email);
        return userRepository.save(newUser);
    }

    public Set<Deck> getStudiedDecks(Long id){
        User user = userRepository.findById(id).orElseThrow();
        return user.getStudiedDecks();
    }

    public User resolveUser(Authentication authentication) {
        if (authentication == null || authentication.getName() == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Missing authentication");
        }
        User user = userRepository.findByEmail(authentication.getName());
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found");
        }
        return user;
    }
}
