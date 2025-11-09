package com.test.note;


import org.spring.hibernate.annotation.Entity;
import org.spring.hibernate.annotation.Id;
import org.spring.hibernate.annotation.Table;

import java.io.Serializable;

@Entity
@Table(name = "notes")
public class Note implements Serializable {
    @Id
    private Long id;
    private String title;
    private String content;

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

    public void setId(Long id) {
        this.id = id;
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
}
