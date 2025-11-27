package com.example.blog;

import jakarta.persistence.*;

@Entity
public class Article {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(unique = true, nullable = false)
    private Long id;

    private String title;
    private String content;
    private String tag;

    public Article() {}

    public Article(String title, String content) {

        this.title = title;
        this.content = content;
    }

    public Article(String title, String content, String tag) {
        this.title = title;
        this.content = content;
        this.tag = tag;
    }

    /*public Article(Long id, String title, String content) {

        this.id = id;
        this.title = title;
        this.content = content;
    }*/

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

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    // fields, getters and setters

}