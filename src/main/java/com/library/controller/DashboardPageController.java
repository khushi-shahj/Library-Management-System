package com.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.library.entity.Book;
import com.library.repository.BookIssueRepository;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;

@Controller
public class DashboardPageController {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private BookIssueRepository issueRepository;

    @GetMapping("/dashboard-ui")
    public String dashboard(Model model) {

        List<Book> books = bookRepository.findAll();

        long totalBooks = books.size();

        int availableBooks = 0;
        int issuedBooks = 0;

        for (Book book : books) {

            if (book.getAvailableQuantity() != null) {
                availableBooks += book.getAvailableQuantity();
            }

            if (book.getQuantity() != null &&
                book.getAvailableQuantity() != null) {

                issuedBooks +=
                        (book.getQuantity()
                                - book.getAvailableQuantity());
            }
        }

        model.addAttribute("totalBooks", totalBooks);
        model.addAttribute("availableBooks", availableBooks);
        model.addAttribute("issuedBooks", issuedBooks);
        model.addAttribute("totalMembers",
                memberRepository.count());

        return "dashboard";
    }
}