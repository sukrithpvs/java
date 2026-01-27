package com.example.domain;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class appconfig {

    @Bean("book")
    @Primary
    public book getbook(){
        return new book();
    }
    @Bean("book1")
    public book getboo1(){
        book bb=new book("abc",20);
        return bb;
    }

    @Bean
    public car getcar(){
        return new car();
    }

    @Bean
    public engine getengine(){
        return new engine();
    }


}
