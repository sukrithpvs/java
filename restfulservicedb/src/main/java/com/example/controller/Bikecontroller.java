package com.example.controller;

import com.example.model.bike;
import com.example.repo.bikerepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/bike")
public class Bikecontroller {
    ArrayList<bike> bikelist = new ArrayList();

//    public bikecontroller(){
//
//        booklist.add(new book("a",5,"I"));
//        booklist.add(new book("a",5,"I"));
//    }

    //@RequestMapping("/booklist")
    @Autowired
    bikerepo br;
    @GetMapping("/bikelist")
    public List<bike> showbikelist(){

        return  br.findAll();
    }




    @GetMapping("/findbike/{id}")
    public Optional<bike> findbike(@PathVariable int id){
        return br.findById(id);

    }



    @PostMapping("/addbike")
    public bike addbook(@RequestBody bike newbike)
    {
        br.save(newbike);
        return newbike;
    }

    @PutMapping("/updatebook/{id}")
    public bike updatebook(@RequestBody bike newbike,@PathVariable int id)
    {
        Optional<bike> temp=br.findById(id);
        temp.get().setName(newbike.getName());
        temp.get().setPrice(newbike.getPrice());
        temp.get().setModel(newbike.getModel());
        br.save(temp.get());
        return newbike;
    }



    @DeleteMapping("deletebook/{id}")
    public void deletebook(@PathVariable int id){
        br.deleteById(id);

    }

}
