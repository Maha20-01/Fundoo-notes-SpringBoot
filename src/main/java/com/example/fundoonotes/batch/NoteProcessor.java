package com.example.fundoonotes.batch;

import com.example.fundoonotes.entity.Note;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class NoteProcessor implements ItemProcessor<Note, Note> {

    @Override
    public Note process(Note note) {
        note.setUserEmail("batch@system");
        return note;
    }
}