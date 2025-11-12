package com.secure.notes.controllers;

import com.secure.notes.models.Note;
import com.secure.notes.services.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @PostMapping
    public ResponseEntity<Note> createNoteForUser(String owner, String content){
        return ResponseEntity.ok(noteService.createNote(owner,content));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Note> updateNoteForUser(@PathVariable Long id, String owner, String content){
        return ResponseEntity.ok(noteService.updateNote(id,owner,content));
    }

    @PostMapping("/{id}")
    public ResponseEntity<Void> deleteNoteForUser(@PathVariable Long id, String owner){
        noteService.deleteNote(id,owner);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Note>> getNotesForUser(String owner){
        return ResponseEntity.ok(noteService.getNotesOfOwner(owner));
    }
}
