package com.library.management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.library.management.entity.Author;
import com.library.management.repository.AuthorRepository;

@Service
public class AuthorService {

	private final AuthorRepository authorRepository;

	public AuthorService(AuthorRepository authorRepository) {
		this.authorRepository = authorRepository;
	}

	public Author saveAuthor(Author author) {

		return authorRepository.save(author);

	}

	public List<Author> getAllAuthors() {
		return authorRepository.findAll();

	}

	public Author getAuthorById(Long id) {

		Optional<Author> author = authorRepository.findById(id);

		return author.orElse(null);
	}

	public Author updateAuthor(Long id, Author updatedAuthor) {

		Optional<Author> optionalAuthor = authorRepository.findById(id);

		if (optionalAuthor.isPresent()) {

			Author existingAuthor = optionalAuthor.get();

			existingAuthor.setName(updatedAuthor.getName());
			existingAuthor.setNationality(updatedAuthor.getNationality());

			return authorRepository.save(existingAuthor);
		}

		return null;
	}
	
	public void deleteAuthor(Long id) {
	    authorRepository.deleteById(id);
	}
}
