package com.example.blog;

public class ArticleNotFoundException extends Exception {
    public ArticleNotFoundException(Long id) {
        super("Could not find article with id: " + id);
    }

}
