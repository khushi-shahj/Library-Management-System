package com.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.library.entity.Book;
import com.library.repository.BookIssueRepository;
import com.library.repository.BookRepository;

@Controller
public class BooksPageController {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BookIssueRepository issueRepository;

    @GetMapping("/books-ui")
    public String books(Model model) {

        model.addAttribute("book", new Book());
        model.addAttribute("books", bookRepository.findAll());

        return "books";
    }

    @PostMapping("/books-ui/save")
    public String saveBook(@ModelAttribute Book book,
                           RedirectAttributes redirectAttributes) {

        boolean isEdit = (book.getId() != null);

        if (book.getAvailableQuantity() == null) {
            book.setAvailableQuantity(book.getQuantity());
        }

        bookRepository.save(book);

        if (isEdit) {
            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Book updated successfully!");
        } else {
            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Book added successfully!");
        }

        return "redirect:/books-ui";
    }

    @GetMapping("/books-ui/edit/{id}")
    public String editBook(@PathVariable Long id,
                           Model model) {

        Book book =
                bookRepository.findById(id)
                        .orElse(null);

        model.addAttribute("book", book);
        model.addAttribute("books",
                bookRepository.findAll());

        return "books";
    }

    @GetMapping("/books-ui/delete/{id}")
    public String deleteBook(@PathVariable Long id,
                             RedirectAttributes redirectAttributes) {

        Book book =
                bookRepository.findById(id)
                        .orElse(null);

        if (book != null) {

            issueRepository.deleteByBook(book);

            bookRepository.delete(book);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Book deleted successfully!");
        }

        return "redirect:/books-ui";
    }
}