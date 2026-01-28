package com.example.service;

import com.example.model.book;
import com.example.repo.bookrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class bookserice {
    @Autowired
    bookrepo br;
    public List<book> getAllBooks(){
        return  br.findAll();
    }
    public book addonebook(@RequestBody book newbook)
    {
        br.save(newbook);
        return newbook;
    }
    public book updateonebook(@RequestBody book newbook,@PathVariable int id)
    {
        Optional<book> temp=br.findById(id);
        temp.get().setAuthor(newbook.getAuthor());
        temp.get().setPrice(newbook.getPrice());
        temp.get().setTitle(newbook.getTitle());
        br.save(temp.get());
        return newbook;
    }


    public List<book> showbooklist(){

        return  br.findAll();
    }

    public Optional<book> findonebook(@PathVariable int id){
        return br.findById(id);

    }


    public void deleteonebook(@PathVariable int id){
        br.deleteById(id);

    }

}
