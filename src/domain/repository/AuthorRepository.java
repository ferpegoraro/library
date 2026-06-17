package domain.repository;

import domain.entity.Author;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AuthorRepository {
  void create(Author author);

  Optional<Author> findById(UUID id);

  List<Author> findAll();

  void save(Author author);

  void delete(UUID id);
}
