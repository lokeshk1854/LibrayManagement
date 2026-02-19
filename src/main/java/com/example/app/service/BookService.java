package com.example.app.service;

import java.util.List;
import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.app.entity.Book;

import com.example.app.repository.BookRepository;



@Service
public class BookService {
	
	@Autowired
	public BookRepository bookrepo ;
	
	public Book addBook(Book book) {
		book.setAvailable(true);
		return bookrepo.save(book);
	}
	
	public List<Book> getAllBook() {
		return bookrepo.findAll();
	}

	
}
