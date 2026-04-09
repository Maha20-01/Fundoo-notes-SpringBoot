package com.example.fundoonotes.service.impl;

import com.example.fundoonotes.entity.Note;
import com.example.fundoonotes.repository.NoteRepository;
import com.example.fundoonotes.service.NotesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotesServiceImpl implements NotesService {

    @Autowired
    private NoteRepository repository;

    private String getLoggedInUser() {
        return SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();
    }

    @Override
    public Note create(Note note) {
        note.setUserEmail(getLoggedInUser());
        return repository.save(note);
    }

    @Override
    public List<Note> getAll() {
        return repository.findByUserEmail(getLoggedInUser());
    }

    @Override
    public Note update(Long id, Note note) {
        Note existing = repository.findById(id).orElseThrow();
        existing.setTitle(note.getTitle());
        existing.setContent(note.getContent());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}