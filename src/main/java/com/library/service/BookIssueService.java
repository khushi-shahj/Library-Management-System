package com.library.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.entity.Book;
import com.library.entity.BookIssue;
import com.library.entity.Member;
import com.library.repository.BookIssueRepository;
import com.library.repository.BookRepository;

@Service
public class BookIssueService {

    @Autowired
    private BookIssueRepository bookIssueRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private EmailService emailService;

    public List<BookIssue> getAllIssues() {
        return bookIssueRepository.findAll();
    }

    public BookIssue issueBook(BookIssue issue) {

        Book book = issue.getBook();
        Member member = issue.getMember();

        if (book.getAvailableQuantity() <= 0) {
            throw new RuntimeException("Book not available");
        }

        book.setAvailableQuantity(
                book.getAvailableQuantity() - 1);

        bookRepository.save(book);

        issue.setIssueDate(LocalDate.now());
        issue.setDueDate(LocalDate.now().plusDays(14));
        issue.setStatus("ISSUED");
        issue.setFine(0.0);

        BookIssue savedIssue =
                bookIssueRepository.save(issue);

        String subject =
                "Book Issued Successfully";

        String body =
                "Hello " + member.getName() + ",\n\n"
                + "Book: " + book.getTitle() + "\n"
                + "Issue Date: " + savedIssue.getIssueDate() + "\n"
                + "Due Date: " + savedIssue.getDueDate() + "\n\n"
                + "Please return the book before the due date.\n\n"
                + "Library Management System";

        emailService.sendEmail(
                member.getEmail(),
                subject,
                body);

        return savedIssue;
    }

    public BookIssue returnBook(Long issueId) {

        BookIssue issue =
                bookIssueRepository.findById(issueId)
                        .orElseThrow();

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

        BookIssue savedIssue =
                bookIssueRepository.save(issue);

        String subject =
                "Book Returned Successfully";

        String body =
                "Hello "
                + issue.getMember().getName()
                + ",\n\n"

                + "Book: "
                + issue.getBook().getTitle()
                + "\n"

                + "Return Date: "
                + savedIssue.getReturnDate()
                + "\n"

                + "Fine: ₹"
                + savedIssue.getFine()
                + "\n\n"

                + "Thank you.\n\n"
                + "Library Management System";

        emailService.sendEmail(
                issue.getMember().getEmail(),
                subject,
                body);

        return savedIssue;
    }
}