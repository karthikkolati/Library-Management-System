package com.library.management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.library.management.entity.Book;
import com.library.management.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {

	private final BookService bookService;

	public BookController(BookService bookService) {
		this.bookService = bookService;
	}

	@PostMapping
	public Book saveBook(@RequestBody Book book) {
		return bookService.saveBook(book);
	}
	
	@GetMapping
	public List<Book> getAllBooks(){
		return bookService.getAllBooks();
	}
	
	@GetMapping("/{id}")
	public Book getById(@PathVariable Long id) {
		return bookService.getById(id);
	}
	
	@PutMapping("/{id}")
	public Book updateBook(
	        @PathVariable Long id,
	        @RequestBody Book book) {

	    return bookService.updateBook(id, book);
	}
	
	
	@DeleteMapping("/{id}")
	public String deleteById(@PathVariable Long id) {
		bookService.deleteById(id);
		
		return "Book deleted successfully";
	}
}