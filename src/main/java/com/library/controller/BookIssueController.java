package com.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.library.entity.BookIssue;
import com.library.service.BookIssueService;

@RestController
@RequestMapping("/issues")
public class BookIssueController {

    @Autowired
    private BookIssueService bookIssueService;

    @GetMapping
    public List<BookIssue> getAllIssues() {
        return bookIssueService.getAllIssues();
    }

    @PostMapping
    public BookIssue issueBook(@RequestBody BookIssue issue) {
        return bookIssueService.issueBook(issue);
    }

    @PutMapping("/return/{id}")
    public BookIssue returnBook(@PathVariable Long id) {
        return bookIssueService.returnBook(id);
    }
}