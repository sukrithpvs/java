package com.example.domain;

public class book {
    private String title;
    private int price;
    
    public book(){
        
    }
    public book(String title,int price){
        this.title=title;
        this.price=price;
    }

    public String getTitle() {
        return title;
    }
    public int getPrice(){
        return price;
    }

    public void setTitle(String title) {
        this.title=title;
    }
}
