package org.example.ex_01.service;
import org.example.ex_01.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private List<Book> books=new ArrayList<>();
    private Long currentId=1L;

    public List<Book> getAll(){

        return books;
    }

    public Book getById(Long id){

        return books.stream()
                .filter(book->book.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Book create(Book book){

        book.setId(currentId++);
        books.add(book);

        return book;
    }

    public Book update(Long id,Book newBook){

        Book book=getById(id);

        if(book==null){
            return null;
        }

        book.setTitle(newBook.getTitle());
        book.setAuthor(newBook.getAuthor());
        book.setPrice(newBook.getPrice());

        return book;
    }

    public boolean delete(Long id){

        Book book=getById(id);

        if(book==null){
            return false;
        }

        books.remove(book);

        return true;
    }

}
