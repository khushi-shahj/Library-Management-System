package com.library.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.entity.Book;
import com.library.entity.BookIssue;
import com.library.repository.BookIssueRepository;
import com.library.repository.BookRepository;

@Service
public class BookIssueService {

    @Autowired
    private BookIssueRepository bookIssueRepository;

    @Autowired
    private BookRepository bookRepository;

    public List<BookIssue> getAllIssues() {
        return bookIssueRepository.findAll();
    }

    public BookIssue issueBook(BookIssue issue) {

        Book book = issue.getBook();

        if (book.getAvailableQuantity() <= 0) {
            throw new RuntimeException("Book not available");
        }

        book.setAvailableQuantity(book.getAvailableQuantity() - 1);
        bookRepository.save(book);

        issue.setIssueDate(LocalDate.now());
        issue.setDueDate(LocalDate.now().plusDays(14));
        issue.setStatus("ISSUED");
        issue.setFine(0.0);

        return bookIssueRepository.save(issue);
    }

    public BookIssue returnBook(Long issueId) {

        BookIssue issue =
                bookIssueRepository.findById(issueId).orElseThrow();

        issue.setReturnDate(LocalDate.now());
        issue.setStatus("RETURNED");

        long lateDays =
                ChronoUnit.DAYS.between(
                        issue.getDueDate(),
                        LocalDate.now());

        if (lateDays > 0) {
            issue.setFine(lateDays * 5.0);
        } else {
            issue.setFine(0.0);
        }

        Book book = issue.getBook();

        book.setAvailableQuantity(
                book.getAvailableQuantity() + 1);

        bookRepository.save(book);

        return bookIssueRepository.save(issue);
    }
}