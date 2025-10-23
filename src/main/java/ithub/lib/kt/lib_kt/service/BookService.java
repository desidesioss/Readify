package ithub.lib.kt.lib_kt.service;

import ithub.lib.kt.lib_kt.dto.CreateBookRequest;
import ithub.lib.kt.lib_kt.model.Book;
import java.util.List;

public interface BookService {

    List<Book> findAll();

    Book create(CreateBookRequest request);
}
