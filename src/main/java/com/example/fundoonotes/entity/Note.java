package com.example.fundoonotes.entity;

import jakarta.persistence.*;

@Entity
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private boolean pinned;
    private boolean archived;
    private boolean trashed;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}