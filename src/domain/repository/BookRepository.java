package domain.repository;

import domain.entity.Book;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BookRepository {
  void create(Book book);

  Optional<Book> findById(UUID id);

  List<Book> findAll();

  void save(Book book);

  void delete(UUID id);
}
