package com.Spring.LibraryManagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Spring.LibraryManagement.entit.*;
import com.Spring.LibraryManagement.repository.*;

import java.util.*;

@Service
public class LibraryService {

    @Autowired
    private MemberRepository memberRepo;

    @Autowired
    private BookRepository bookRepo;

    @Autowired
    private AuthorRepository authorRepo;

    // Add new author
    public Author addAuthor(Author author) {
        return authorRepo.save(author);
    }

    // Add new book
    public Book addBook(Book book) {
        return bookRepo.save(book);
    }

    // Add new member
    public Member addMember(Member member) {
        return memberRepo.save(member);
    }

    // Transactional method to borrow a book
    @Transactional
    public String borrowBook(Long memberId, Long bookId) {
        Member member = memberRepo.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found"));

        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getStock() < 1) {
            throw new RuntimeException("Book out of stock! Transaction rolled back.");
        }

        // Decrement stock
        book.setStock(book.getStock() - 1);
        bookRepo.save(book);

        // Initialize borrowedBooks list if null
        if (member.getBorrowedBooks() == null) {
            member.setBorrowedBooks(new ArrayList<>());
        }

        // Add book to member’s borrowed list
        member.getBorrowedBooks().add(book);
        memberRepo.save(member);

        return "Book borrowed successfully!";
    }

    // View all borrowed books by a member
    public List<Book> getBorrowedBooks(Long memberId) {
        Member member = memberRepo.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found"));
        return member.getBorrowedBooks();
    }

    // View all books
    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    // View all authors
    public List<Author> getAllAuthors() {
        return authorRepo.findAll();
    }
}