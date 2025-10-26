package com.Spring.LibraryManagement.controlle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Spring.LibraryManagement.entit.*;
import com.Spring.LibraryManagement.service.LibraryService;

import java.util.List;

@RestController
@RequestMapping("/api/library")
public class LibraryController {

    @Autowired
    private LibraryService libraryService;

    // Add new author
    @PostMapping("/authors")
    public Author addAuthor(@RequestBody Author author) {
        return libraryService.addAuthor(author);
    }

    // Add new book
    @PostMapping("/books")
    public Book addBook(@RequestBody Book book) {
        return libraryService.addBook(book);
    }

    // Add new member
    @PostMapping("/members")
    public Member addMember(@RequestBody Member member) {
        return libraryService.addMember(member);
    }

    // Borrow a book
    @PostMapping("/borrow/{memberId}/{bookId}")
    public String borrowBook(@PathVariable Long memberId, @PathVariable Long bookId) {
        return libraryService.borrowBook(memberId, bookId);
    }

    // Get borrowed books of a member
    @GetMapping("/borrowed/{memberId}")
    public List<Book> getBorrowedBooks(@PathVariable Long memberId) {
        return libraryService.getBorrowedBooks(memberId);
    }

    // Get all books
    @GetMapping("/books")
    public List<Book> getAllBooks() {
        return libraryService.getAllBooks();
    }

    // Get all authors
    @GetMapping("/authors")
    public List<Author> getAllAuthors() {
        return libraryService.getAllAuthors();
    }
}
