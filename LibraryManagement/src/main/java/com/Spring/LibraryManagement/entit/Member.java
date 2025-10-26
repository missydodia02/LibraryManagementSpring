package com.Spring.LibraryManagement.entit;

import jakarta.persistence.*;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

//import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity

public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Owning side of Many-to-Many relationship with Book
    @ManyToMany
    @JoinTable(
        name = "member_books",
        joinColumns = @JoinColumn(name = "member_id"),
        inverseJoinColumns = @JoinColumn(name = "book_id")
    )
    //@JsonIgnore
    @JsonManagedReference
    private List<Book> borrowedBooks;

	public List<Book> getBorrowedBooks() {
		return borrowedBooks;
	}

	public void setBorrowedBooks(List<Book> borrowedBooks) {
		this.borrowedBooks = borrowedBooks;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Member(Long id, String name, List<Book> borrowedBooks) {
		super();
		this.id = id;
		this.name = name;
		this.borrowedBooks = borrowedBooks;
	}

	public Member() {
		super();
	}
	
}