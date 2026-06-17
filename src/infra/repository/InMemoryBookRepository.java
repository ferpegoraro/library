package infra.repository;

import domain.entity.Book;
import domain.repository.BookRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class InMemoryBookRepository implements BookRepository {
  private List<Book> itens = new ArrayList<>();

  @Override
  public void create(Book book) {
    this.itens.add(book);
  }

  @Override
  public Optional<Book> findById(UUID id) {
    for (Book book : itens) {
      if (book.getId().equals(id)) {
        return Optional.of(book);
      }
    }

    return Optional.empty();
  }

  @Override
  public List<Book> findAll() {
    return this.itens;
  }

  @Override
  public void save(Book book) {
    for (int i = 0; i < itens.size(); i++) {
      if (itens.get(i).getId().equals(book.getId())) {
        itens.set(i, book);
        return;
      }
    }
  }

  @Override
  public void delete(UUID id) {
    itens.removeIf(book -> book.getId().equals((id)));
  }
}
