package com.Spring.LibraryManagement.entit;

import jakarta.persistence.*;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

//import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity

public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private int stock;

    public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	// Many books can be written by one author
    @ManyToOne
    @JoinColumn(name = "author_id")
    @JsonBackReference
    private Author author;

    // Many members can borrow many books
    @ManyToMany(mappedBy = "borrowedBooks")
    @JsonBackReference

    //@JsonIgnore
    private List<Member> members;

	public Book(Long id, String title, int stock, Author author, List<Member> members) {
		super();
		this.id = id;
		this.title = title;
		this.stock = stock;
		this.author = author;
		this.members = members;
	}

	public Book() {
		super();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Author getAuthor() {
		return author;
	}

	public void setAuthor(Author author) {
		this.author = author;
	}

	public List<Member> getMembers() {
		return members;
	}

	public void setMembers(List<Member> members) {
		this.members = members;
	}

	@Override
	public String toString() {
		return "Book [id=" + id + ", title=" + title + ", stock=" + stock + ", author=" + author + ", members="
				+ members + "]";
	}
    
}
