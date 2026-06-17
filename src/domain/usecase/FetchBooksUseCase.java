package domain.usecase;

import domain.entity.Book;
import domain.entity.Book.BookStatus;
import domain.repository.BookRepository;
import java.util.ArrayList;
import java.util.List;

public class FetchBooksUseCase {
  private BookRepository bookRepository;

  public FetchBooksUseCase(BookRepository bookRepository) {
    this.bookRepository = bookRepository;
  }

  public List<Book> execute() {
    List<Book> books = bookRepository.findAll();
    List<Book> available = new ArrayList<>();

    for (Book book : books) {
      if (book.getStatus() == BookStatus.AVAILABLE) {
        available.add(book);
      }
    }

    return available;
  }
}
