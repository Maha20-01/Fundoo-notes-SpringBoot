package com.example.fundoonotes.service;

import com.example.fundoonotes.entity.Note;

import java.util.List;

public interface NotesService {
    Note create(Note note);
    List<Note> getAll();
    Note update(Long id, Note note);
    void delete(Long id);
}
