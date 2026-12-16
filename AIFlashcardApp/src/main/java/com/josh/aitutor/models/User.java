package com.josh.aitutor.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;

    // constructor
    public User(String email){
        this.email = email;
    }

    // empty no args constructor
    public User(){

    }

    // Establishes many to many db relationship
    // joinColumns represents FK for this model - user
    // inverseJoinColumns represents FK from target class - deck

    @ManyToMany
    @JoinTable(
            name = "user_decks",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "deck_id")
    )
    private Set<Deck> studiedDecks = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "user_mistake_cards",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "flashcard_id")
    )
    private List<Flashcard> mistakeCards = new ArrayList<>();

    @OneToMany(mappedBy = "creator")
    private List<Deck> createdDecks = new ArrayList<>();

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;
    // stores hashed user passwords

    // getters
    public String getEmail(){
        return email;
    }

    public Long getId() { return id;}

    @JsonIgnore
    public Set<Deck> getStudiedDecks(){
        return studiedDecks;
    }

    @JsonIgnore
    public List<Flashcard> getMistakeCards() { return mistakeCards; }

    @JsonIgnore
    public List<Deck> getCreatedDecks() {return createdDecks;}

    @JsonIgnore
    public String getPasswordHash() {return passwordHash;}

    // setters
    public void setEmail(String email){
        this.email = email;
    }

    public void setCreatedDecks(List<Deck> createdDecks) {
        this.createdDecks = createdDecks;
    }

    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash;}
}
