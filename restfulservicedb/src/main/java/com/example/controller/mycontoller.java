package com.example.controller;


import com.example.model.book;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.awt.print.Book;
import java.util.ArrayList;
import java.util.List;

@RestController
public class mycontoller {
    public mycontoller(){
        list.add("test");
        list.add("test2");
//        booklist.add(new book("a",5,"I"));
//        booklist.add(new book("a",5,"I"));
    }
    ArrayList<String> list = new ArrayList();
//    ArrayList<book>  booklist = new ArrayList();

//    @RequestMapping(value="/hello",method= RequestMethod.GET)
    @GetMapping("/hello")
    public String greeting(){
        return "Hello";
    }

    @RequestMapping("/showlist")
    public List<String> showlist(){
        return list;
    }
    
    
//    @RequestMapping("/booklist")
//    public ArrayList<book> showbooklist(){
//        return booklist;
//    }




    
    
}
