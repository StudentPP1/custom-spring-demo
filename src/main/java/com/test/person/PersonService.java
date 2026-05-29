package com.test.person;

import com.test.note.Note;

import java.util.List;

public interface PersonService {
    Person createPerson(PersonDto personDto);

    void deletePerson(Long id);

    PersonDto updatePerson(Person person);

    Person getPerson(Long id);

    List<Note> getPersonNotes(Long id);
}
