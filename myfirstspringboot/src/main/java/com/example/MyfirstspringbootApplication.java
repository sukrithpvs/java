package com.example;

import com.example.domain.appconfig;
import com.example.domain.book;
import com.example.domain.car;
import org.springframework.context.ApplicationContext;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class MyfirstspringbootApplication {

	public static void main(String[] args) {

//        SpringApplication.run(MyfirstspringbootApplication.class, args);
        ApplicationContext context = new AnnotationConfigApplicationContext(appconfig.class);
       //  book b1 =new book();
//        book b1=context.getBean("book",book.class);
//        b1.setTitle("hello");
//        System.out.println(b1.getTitle());



//
//        book bb=context.getBean("book1",book.class);
//        System.out.println(bb.getTitle());

        car c1=context.getBean(car.class);
        c1.setBrand("Audi");
        System.out.println(c1.getBrand());
        c1.show();











	}



}
