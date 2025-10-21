package com.secure.notes.service.impl;

import com.secure.notes.model.Note;
import com.secure.notes.repository.NoteRepository;
import com.secure.notes.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteServiceImpl implements NoteService {

    @Autowired
    private NoteRepository noteRepository;

    public Note createNote(String owner, String content){
        Note note = new Note();
        note.setOwner(owner);
        note.setContent(content);
        return noteRepository.save(note);
    }

    public Note updateNote(Long id, String owner, String content){
        Note note = noteRepository.findById(id).orElseThrow(() -> new RuntimeException("Note Not Found"));
        note.setContent(content);
        return noteRepository.save(note);
    }

    public void deleteNote(Long id, String owner){
        noteRepository.deleteById(id);
    }

    public List<Note> getNotesOfOwner(String owner){
        return noteRepository.findByOwner(owner);
    }
}
