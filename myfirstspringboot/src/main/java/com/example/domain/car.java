package com.example.domain;

import org.springframework.beans.factory.annotation.Autowired;

public class car {
    private String brand;
    @Autowired
    engine engine;
    private int price;


    public void show(){
        System.out.println("this car has:"+engine.type);
    }

    public String getBrand() {
        return brand;
    }

    public engine getEngine() {
        return engine;
    }

    public void setEngine(engine engine) {
        this.engine = engine;
    }

    public void setBrand(String brand) {
    this.brand=brand;
    }


}
