package com.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.library.dto.IssueForm;
import com.library.entity.Book;
import com.library.entity.BookIssue;
import com.library.entity.Member;
import com.library.repository.BookIssueRepository;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;
import com.library.service.BookIssueService;

@Controller
public class IssuePageController {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private BookIssueRepository issueRepository;

    @Autowired
    private BookIssueService issueService;

    @GetMapping("/issues-ui")
    public String issues(Model model) {

        model.addAttribute("issueForm", new IssueForm());

        model.addAttribute("books",
                bookRepository.findAll());

        model.addAttribute("members",
                memberRepository.findAll());

        model.addAttribute("issues",
                issueRepository.findAll());

        return "issues";
    }

    @PostMapping("/issues-ui/save")
    public String issueBook(@ModelAttribute IssueForm form,
                            RedirectAttributes redirectAttributes) {

        Book book =
                bookRepository.findById(
                        form.getBookId()).orElse(null);

        Member member =
                memberRepository.findById(
                        form.getMemberId()).orElse(null);

        if (book != null && member != null) {

            BookIssue issue = new BookIssue();

            issue.setBook(book);
            issue.setMember(member);

            issueService.issueBook(issue);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Book issued successfully to "
                            + member.getName());
        }

        return "redirect:/issues-ui";
    }

    @GetMapping("/issues-ui/return/{id}")
    public String returnBook(@PathVariable Long id,
                             RedirectAttributes redirectAttributes) {

        BookIssue issue =
                issueService.returnBook(id);

        if (issue.getFine() > 0) {

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Book returned successfully. Fine: ₹"
                            + issue.getFine());

        } else {

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Book returned successfully.");
        }

        return "redirect:/issues-ui";
    }
}