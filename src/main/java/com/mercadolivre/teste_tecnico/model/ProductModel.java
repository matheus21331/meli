package com.mercadolivre.teste_tecnico.model;


import java.util.ArrayList;
import java.util.List;

public class ProductModel {

    private Long id;
    private String title;
    private String description;
    private Double price;
    private String store;
    private List<CommentModel> comments;

    public ProductModel() {
        this.comments = new ArrayList<>();
    }

    public ProductModel(Long id, String title, String description, Double price, String store) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.store = store;
        this.comments = new ArrayList<>();
    }

    // Getters and Setters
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getStore() {
        return store;
    }

    public void setStore(String store) {
        this.store = store;
    }

    public List<CommentModel> getComments() {
        return comments;
    }

    public void setComments(List<CommentModel> comments) {
        this.comments = comments;
    }

    public void addComment(CommentModel comment) {
        this.comments.add(comment);
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", store='" + store + '\'' +
                ", comments=" + comments +
                '}';
    }
}
