package com.secure.notes.service;

import com.secure.notes.model.Note;

import java.util.List;

public interface NoteService {
    Note createNote(String owner, String content);

    Note updateNote(Long id, String owner, String content);

    void deleteNote(Long id, String owner);

    List<Note> getNotesOfOwner(String owner);
}
