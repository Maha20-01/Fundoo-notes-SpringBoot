package com.example.fundoonotes.controller;

import com.example.fundoonotes.entity.Note;
import com.example.fundoonotes.service.NotesService;
import com.example.fundoonotes.service.RedisService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/notes")
public class NotesController {

    @Autowired
    private NotesService service;

    @Autowired
    private RedisService redisService;

    @PostMapping
    public Note create(@RequestBody Note note) {
        return service.create(note);
    }

    @GetMapping
    public List<Note> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public Note update(@PathVariable Long id, @RequestBody Note note) {
        return service.update(id, note);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted";
    }

    @PostMapping("/logout")
    public String logout(HttpServletRequest request) {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return "Invalid token";
        }

        String token = authHeader.substring(7);
        redisService.blacklistToken(token);

        return "Logged out";
    }
}