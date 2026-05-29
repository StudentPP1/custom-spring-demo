package com.test.note;


import com.test.person.Person;
import org.spring.annotation.JsonIgnore;
import org.spring.hibernate.annotation.*;

import java.io.Serializable;

@Entity
@Table(name = "notes")
public class Note implements Serializable {
    @Id
    private Long id;
    private String title;
    private String content;

    @JsonIgnore
    @ManyToOne // by default EAGER
    @JoinColumn(name = "person_id")
    private Person person;

    public Note(String title, String text) {
        this.title = title;
        this.content = text;
    }

    public Note() {

    }

    @Override
    public String toString() {
        return "Note{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                '}';
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }
}
