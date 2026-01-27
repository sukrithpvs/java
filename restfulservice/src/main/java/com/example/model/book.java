package com.example.model;

public class book {
    private String title;
    private int price;
    private String author;

    public book(String title) {
        this.title = title;
    }

    public book(String title, int price, String author) {
        this.title = title;
        this.price = price;
        this.author = author;
    }

    public book() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}
