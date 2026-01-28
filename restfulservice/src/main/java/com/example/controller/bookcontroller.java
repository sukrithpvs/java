package com.example.controller;

import com.example.model.book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/books")
public class bookcontroller {
    ArrayList<book> booklist = new ArrayList();

    public bookcontroller(){

        booklist.add(new book("a",5,"I"));
        booklist.add(new book("a",5,"I"));
    }

    //@RequestMapping("/booklist")
    @GetMapping("/booklist")
    public ArrayList<book> showbooklist(){
        return booklist;
    }
    @GetMapping("/findbook/{id}")
    public book findbook(@PathVariable int id){
       return  booklist.get(id);

    }



    @PostMapping("/addbook")
    public book addbook(@RequestBody book newbook)
    {
        booklist.add(newbook);
        return newbook;
    }

    @PutMapping("/updatebook/{id}")
        public book updatebook(@RequestBody book newbook,@PathVariable int id)
    {
            booklist.set(id,newbook);
            return newbook;
        }



    @DeleteMapping("deletebook/{id}")
        public void deletebook(@PathVariable int id){
            booklist.remove(id);

        }

}
