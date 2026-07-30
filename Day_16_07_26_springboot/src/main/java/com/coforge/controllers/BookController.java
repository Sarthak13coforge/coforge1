package com.coforge.controllers;

import com.coforge.dao.BookDao;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.coforge.entities.Book;
import com.coforge.service.BookService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;


@RestController

//@Controller    // these 2 comes under restcontroller
//@ResponseBody
public class BookController {
	
	
//	@GetMapping("/hello")
//	public String sayHello() {
//		return "Helloooo........Happyyyyyyy";
//	}
	
	
	private static final Logger logger =LoggerFactory.getLogger(BookController.class);
	
	
	
	private final BookDao bookDao;
	@Autowired
	BookService service;


	BookController(BookDao bookDao) {
		this.bookDao = bookDao;
	}
	
	
	@GetMapping("/books")
	public ResponseEntity< List<Book>> getAllBooks(HttpServletRequest request){
		
		logger.info("getAllBooks api started" + LocalDateTime.now());
//		return service.getAllBooks();
		
		logger.info("URIName :{} ", request.getRequestURI() );
		
		logger.info("Method name : {}", request.getMethod());
		List<Book> bookList = service.getAllBooks();
		
		
		logger.info("All Books Retrived");
		logger.info("getAllBooks api Closing : " + LocalDateTime.now());
		return ResponseEntity.status(HttpStatus.OK).body(bookList);
	}
	
	
	@PostMapping("/books")
	public ResponseEntity<Book> addBook(@Valid @RequestBody Book book) {
//		return service.addBook(book);
		Book b = service.addBook(book);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(b);
	}
	
	 // Get Book By Id
    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
//        return service.getBookById(id);
    	Book b = service.getBookById(id);
    	return ResponseEntity.status(HttpStatus.OK)
				.body(b);
    }

    // Update Book
    @PutMapping("/books/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book) {
//        return service.updateBook(id, book);
    	Book b = service.updateBook(id,book);
    	
    	return ResponseEntity.ok(b);
    	
    }

    // Delete Book
    @DeleteMapping("/books/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id) {
        service.deleteBook(id);
//        return "Book deleted successfully";
        	return ResponseEntity.ok("Book Deleted Successfully");
    }
    
    @GetMapping("/books/author/{author}")
    public List<Book> findByAuthor(@PathVariable String author){
    	return service.findByAuthor(author);
    }
    
    @GetMapping("/books/title/{title}")
    public ResponseEntity<Book> findByTitle(@PathVariable String title) {
        return ResponseEntity.ok(service.findByTitle(title));
    }

    @GetMapping("/books/mobile/{authorMobile}")
    public ResponseEntity<Book> findByAuthorMobile(@PathVariable String authorMobile) {
        return ResponseEntity.ok(service.findByAuthorMobile(authorMobile));
    }
    
}
