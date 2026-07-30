package com.coforge.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.dao.BookDao;
import com.coforge.entities.Book;

@Service
public class BookService {

	@Autowired
	BookDao dao;
	
	public List<Book> getAllBooks() {
		// TODO Auto-generated method stub
		return dao.getAllBooks();
	}
	
	public Book addBook(Book book) {
		return dao.addBook(book);
	}
	
	
	 public Book getBookById(Long id) {
	        return dao.getBookById(id);
	    }

	    public Book updateBook(Long id, Book book) {
	        return dao.updateBook(id, book);
	    }

	    public void deleteBook(Long id) {
	        dao.deleteBook(id);
	    }
	    
	    public List<Book> findByAuthor(String author){
	    	return dao.findByAuthor(author);
	    }
	    
	    public Book findByTitle(String title) {
	        return dao.findByTitle(title);
	    }

	    public Book findByAuthorMobile(String authorMobile) {
	        return dao.findByAuthorMobile(authorMobile);
	    }

}
