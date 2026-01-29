package com.example.controller;

import com.example.exception.ResourceNotFoundException;
import com.example.model.book;
import com.example.repo.bookrepo;
import com.example.service.bookserice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/books")
public class bookcontroller {
    ArrayList<book> booklist = new ArrayList();

    public bookcontroller(){

        booklist.add(new book("a",5,"I"));
        booklist.add(new book("a",5,"I"));
    }

    //@RequestMapping("/booklist")
    @Autowired
    bookserice bs;


    @GetMapping("/booklist")
    public List<book> showbooklist(){

        return  bs.showbooklist();
    }




    @GetMapping("/findbook/{id}")
    public ResponseEntity<book> findbook(@PathVariable int id) throws ResourceNotFoundException {
       return bs.findonebook(id);

    }



    @PostMapping("/addbook")
    public book addbook(@RequestBody book newbook)
    {
        return bs.addonebook(newbook);
    }

    @PutMapping("/updatebook/{id}")
        public book updatebook(@RequestBody book newbook,@PathVariable int id)
    {
        return  bs.updateonebook(newbook,id);
    }



    @DeleteMapping("deletebook/{id}")
        public void deletebook(@PathVariable int id){
        bs.deleteonebook(id);

    }

}
