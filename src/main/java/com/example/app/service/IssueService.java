package com.example.app.service;

import java.lang.reflect.Member;
import java.time.LocalDate;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.app.entity.Book;
import com.example.app.entity.Issue;
import com.example.app.repository.BookRepository;
import com.example.app.repository.IssueRepository;

@Service
public class IssueService {

	@Autowired
	public IssueRepository issuerepo ;
	
	@Autowired
	public BookRepository bookrepo ;
	
	public Issue issueBook(Long bookId , Member member) {
		Book book = bookrepo.findById(bookId).orElseThrow();
		
		if(!book.isAvailable()) {
			throw new RuntimeException("book is not available");
		}
		book.setAvailable(false);
		bookrepo.save(book);
		
		Issue issue = new Issue();
        issue.setBook(book);
        issue.setMember(member);
        issue.setIssueDate(LocalDate.now());
        
        return issuerepo.save(issue);
	}
	
	
	
	
	
	
	
	
}
