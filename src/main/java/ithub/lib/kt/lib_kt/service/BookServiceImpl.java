package ithub.lib.kt.lib_kt.service;

import ithub.lib.kt.lib_kt.dto.CreateBookRequest;
import ithub.lib.kt.lib_kt.model.Book;
import ithub.lib.kt.lib_kt.repository.BookRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    @Transactional
    public Book create(CreateBookRequest request) {
        return bookRepository.save(request.toBook());
    }
}
