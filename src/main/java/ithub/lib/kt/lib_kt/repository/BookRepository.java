package ithub.lib.kt.lib_kt.repository;

import ithub.lib.kt.lib_kt.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
