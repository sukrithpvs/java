package com.example.repo;

import com.example.model.book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface bookrepo extends JpaRepository< book,Integer> {

    //    @Query(value="Select * from book b where b.author=?1",nativeQuery = true)
//    public List<Book> findBYAuthor(String author);
    
    @Query(value="Select b from Book b where b.author=?1")
    public List<book> findBYAuthor(String author);


    @GetMapping("findBookByAuthor/{author}")
    public default List<book> findBookByAuthor(@PathVariable String author)
    {
        bookrepo br = null;
        return br.findBYAuthor(author);
    }

}
