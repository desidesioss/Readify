package ithub.lib.kt.lib_kt.controller;

import ithub.lib.kt.lib_kt.dto.CreateBookRequest;
import ithub.lib.kt.lib_kt.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("form", new CreateBookRequest());
        return "books/list";
    }

    @PostMapping
    public String createBook(@Valid @ModelAttribute("form") CreateBookRequest form,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("books", bookService.findAll());
            return "books/list";
        }

        bookService.create(form);
        return "redirect:/books";
    }
}
