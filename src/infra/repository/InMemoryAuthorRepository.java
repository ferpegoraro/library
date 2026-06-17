package infra.repository;

import domain.entity.Author;
import domain.repository.AuthorRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class InMemoryAuthorRepository implements AuthorRepository {
  private List<Author> itens = new ArrayList<>();

  @Override
  public void create(Author author) {
    this.itens.add(author);
  }

  @Override
  public Optional<Author> findById(UUID id) {
    for (Author author : this.itens) {
      if (author.getId().equals(id)) {
        return Optional.of(author);
      }
    }

    return Optional.empty();
  }

  @Override
  public List<Author> findAll() {
    return this.itens;
  }

  @Override
  public void save(Author author) {
    for (int i = 0; i < itens.size(); i++) {
      if (itens.get(i).getId().equals(author.getId())) {
        itens.set(i, author);
        return;
      }
    }
  }

  @Override
  public void delete(UUID id) {
    this.itens.removeIf(author -> author.getId().equals(id));
  }
}
