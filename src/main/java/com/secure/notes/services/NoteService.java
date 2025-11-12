package com.secure.notes.services;

import com.secure.notes.models.Note;

import java.util.List;

public interface NoteService {
    Note createNote(String owner, String content);

    Note updateNote(Long id, String owner, String content);

    void deleteNote(Long id, String owner);

    List<Note> getNotesOfOwner(String owner);
}
