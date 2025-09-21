package com.mercadolivre.teste_tecnico.model;


public class CommentModel {

    private Long id;
    private String author;
    private String message;

    public CommentModel() {}

    public CommentModel(Long id, String author, String message) {
        this.id = id;
        this.author = author;
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    // toString
    @Override
    public String toString() {
        return "Comment{" +
                "id=" + id +
                ", author='" + author + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
