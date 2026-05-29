package com.test.person;

import com.test.note.Note;
import org.spring.hibernate.annotation.*;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "persons")
public class Person implements Serializable {
    @Id
    private Long id;
    private String name;

    @OneToMany(mappedBy = "person", type = FetchType.LAZY)
    private List<Note> notes;

    public Person() {

    }

    public Person(String name) {
        this.name = name;
    }

    public List<Note> getNotes() {
        return notes;
    }

    public void setNotes(List<Note> notes) {
        this.notes = notes;
    }

    public void removeNote(Note note) {
        this.notes.remove(note);
        note.setPerson(null);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", notes=" + notes +
                '}';
    }
}
