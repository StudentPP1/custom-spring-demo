package com.test.person;

import com.test.note.Note;
import org.spring.annotation.*;

import java.util.List;

@RestController(path = "/person")
public class PersonController {
    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @PostMapping(path = "/create")
    public Person createPerson(@RequestBody PersonDto personDto) {
        return personService.createPerson(personDto);
    }

    @GetMapping(path = "/{id}")
    public Person getPerson(@PathVariable("id") Long id) {
        return personService.getPerson(id);
    }

    @GetMapping(path = "/{id}/notes")
    public List<Note> getPersonNotes(@PathVariable("id") Long id) {
        return personService.getPersonNotes(id);
    }

    @DeleteMapping(path = "/{id}")
    public void deletePerson(@PathVariable("id") Long id) {
        personService.deletePerson(id);
    }

    @PutMapping(path = "/update")
    public PersonDto updatePerson(@RequestBody Person person) {
        return personService.updatePerson(person);
    }
}
