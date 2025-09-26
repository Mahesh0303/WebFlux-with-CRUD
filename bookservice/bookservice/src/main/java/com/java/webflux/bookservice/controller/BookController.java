package com.java.webflux.bookservice.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.java.webflux.bookservice.model.Book;
import com.java.webflux.bookservice.service.BookServiceImpl;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/bookservice")
public class BookController {
	
	private BookServiceImpl bookServiceImpl;
	
	public BookController(BookServiceImpl bookServiceImpl) {
		this.bookServiceImpl=bookServiceImpl;
	}
	
	 @GetMapping( "/book/{id}")
	    public Mono<Book> getBookById(@PathVariable String id) {
		 return bookServiceImpl.findById(id);
	        
	    }
	    @GetMapping("/books")
	    public Flux<Book> getAllBooks() {
	    	return bookServiceImpl.findAll();
	        
	    }
	    @PostMapping("/book")
	    public Mono<Book> createBook(@RequestBody Book book) {
	    	return bookServiceImpl.save(book);
	        
	    }
	    @DeleteMapping("/book/{id}")
	    public void deleteBookById(@PathVariable String id) {
	    	bookServiceImpl.deleteById(id);
	    }
}
