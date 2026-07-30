package com.coforge.repositories;

import java.util.List;

import org.springframework.data.annotation.QueryAnnotation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.coforge.entities.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
	
	// prefix findby or getBy to the property name
//	@QueryAnnotation
//	List<Book> findByAuthor(String author);   
	
	
	Book findByTitle(String title);
	
	Book findByAuthorMobile(String authorMobile); 
	
//	@Query(value = "select * from book where author =?", nativeQuery = true)  
//	List<Book> getAllBooksByAuthorName(@Param("author") String author);  // custom api name
	
	
	// jpql queries  java persistance query language here we cant pass *  pass object
	
//	@Query(value = "select b from Book b where author =:author")  
	
	@Query(name = "getAllBooksByAuthor")
	List<Book> getAllBooksByAuthorName(@Param("author") String author);  // custom api name
	
	
	
}
