package com.java.webflux.bookservice.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import com.java.webflux.bookservice.model.Book;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BookRepository extends ReactiveCrudRepository<Book, String>{
Mono<Book> findById(String id);
 Flux<Book> findAll();
  Mono<Book> save(Book book);
  Mono<Void> deleteById(String id);

}
