package com.example.app.entity;

import java.time.LocalDate;
import java.lang.reflect.Member;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Issue {

	@Id
	private long id ;
	
	@ManyToOne
	private Book book ;
	
	@ManyToOne
	private Member member ;
	
	private LocalDate issueDate ;
	private LocalDate returndate ;
	
	
	
	public Issue(long id, Book book, Member member, LocalDate issueDate, LocalDate returndate) {
		super();
		this.id = id;
		this.book = book;
		this.member = member;
		this.issueDate = issueDate;
		this.returndate = returndate;
	}
	public Issue() {
		// TODO Auto-generated constructor stub
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public Book getBook() {
		return book;
	}
	public void setBook(Book book) {
		this.book = book;
	}
	public Member getMember() {
		return member;
	}
	public void setMember(Member member) {
		this.member = member;
	}
	public LocalDate getIssueDate() {
		return issueDate;
	}
	public void setIssueDate(LocalDate issueDate) {
		this.issueDate = issueDate;
	}
	public LocalDate getReturndate() {
		return returndate;
	}
	public void setReturndate(LocalDate returndate) {
		this.returndate = returndate;
	}
	
	
	
}
