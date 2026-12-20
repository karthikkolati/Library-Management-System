package com.library.management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.library.management.entity.Book;
import com.library.management.repository.BookRepository;

@Service
public class BookService {

	private final BookRepository bookRepository;

	public BookService(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}

	public Book saveBook(Book book) {
		return bookRepository.save(book);
	}

	public List<Book> getAllBooks() {
		return bookRepository.findAll();
	}

	public Book getById(Long id) {
		Optional<Book> optionalBook = bookRepository.findById(id);

		return optionalBook.orElse(null);
	}

	public Book updateBook(Long id, Book updatedBook) {

		Optional<Book> optionalBook = bookRepository.findById(id);

		if (optionalBook.isPresent()) {

			Book existingBook = optionalBook.get();

			existingBook.setTitle(updatedBook.getTitle());
			existingBook.setIsbn(updatedBook.getIsbn());
			existingBook.setPublicationYear(updatedBook.getPublicationYear());
			existingBook.setAuthor(updatedBook.getAuthor());

			return bookRepository.save(existingBook);
		}

		return null;
	}
	
	public void deleteById(Long id) {
		 bookRepository.deleteById(id);
	}
}