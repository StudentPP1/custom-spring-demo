package com.test.person;

import com.test.note.Note;
import com.test.note.NoteDto;
import org.spring.annotation.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PersonServiceImpl implements PersonService {
    private final PersonRepository personRepository;

    public PersonServiceImpl(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public Person createPerson(PersonDto personDto) {
        Person person = new Person();
        person.setName(personDto.getName());
        List<Note> noteEntities = personDto.getNotes().stream()
                .map(dto -> {
                    Note note = new Note();
                    note.setTitle(dto.getTitle());
                    note.setContent(dto.getContent());
                    note.setPerson(person);
                    return note;
                })
                .toList();
        person.setNotes(noteEntities);
        return personRepository.save(person);
    }

    @Override
    public void deletePerson(Long id) {
        personRepository.delete(id);
    }

    @Override
    public PersonDto updatePerson(Person person) {
        personRepository.update(person);
        return toDto(personRepository.findById(person.getId()).orElseThrow());
    }

    @Override
    public Person getPerson(Long id) {
        return personRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Note> getPersonNotes(Long id) {
        Optional<Person> person = personRepository.findById(id);
        if (person.isPresent()) {
            return person.get().getNotes();
        }
        return new ArrayList<>();
    }

    private PersonDto toDto(Person person) {
        return new PersonDto(person.getName(), person.getNotes().stream().map(this::noteDto).toList());
    }

    private NoteDto noteDto(Note note) {
        return new NoteDto(note.getTitle(), note.getContent());
    }
}
