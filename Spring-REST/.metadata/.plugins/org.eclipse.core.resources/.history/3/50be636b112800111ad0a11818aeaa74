package com.spring.data.rest.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.spring.data.rest.model.entity.Book;

@RepositoryRestResource(path = "books")
public interface BookRepository extends JpaRepository<Book, Integer> {
	
	
	// localhost:8087/books/search/findByBookNameContaining?bookName=value
	public List<Book> findByBookNameContaining(@Param("name") String bookName);

}
