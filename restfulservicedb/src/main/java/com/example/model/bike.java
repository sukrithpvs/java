package com.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class bike {
    private String name;
    private int price;
    private String model;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @Override
    public String toString() {
        return "bike{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", model='" + model + '\'' +
                ", id=" + id +
                '}';
    }

    public String getName() {
        return name;
    }

    public bike(String name, int price, String model) {
        this.name = name;
        this.price = price;
        this.model = model;
    }

    public bike() {
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}