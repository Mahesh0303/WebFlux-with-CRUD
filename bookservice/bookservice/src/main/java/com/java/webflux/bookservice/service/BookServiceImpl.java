package com.java.webflux.bookservice.service;

import org.springframework.stereotype.Service;

import com.java.webflux.bookservice.model.Book;
import com.java.webflux.bookservice.repository.BookRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class BookServiceImpl {
	
	private BookRepository bookRepository;
	
	public BookServiceImpl(BookRepository bookRepository) {
		this.bookRepository=bookRepository;
	}
	
	
    public Mono<Book> findById(String id) {
        return bookRepository.findById(id);
    }
    
    public Flux<Book> findAll() {
        return bookRepository.findAll();
    }
    
    public Mono<Book> save(Book book) {
        return bookRepository.save(book);
    }
    
    public Mono<Void> deleteById(String id) {
        return bookRepository.deleteById(id);
    }

}
