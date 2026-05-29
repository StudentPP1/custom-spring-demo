package com.test.person;

import com.test.note.NoteDto;

import java.util.List;

public class PersonDto {
    private String name;
    private List<NoteDto> notes;

    public PersonDto() {}

    public PersonDto(String name, List<NoteDto> notes) {
        this.name = name;
        this.notes = notes;
    }

    public String getName() {
        return name;
    }

    public List<NoteDto> getNotes() {
        return notes;
    }
}
