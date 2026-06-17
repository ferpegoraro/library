package domain.entity;

import core.domain.Entity;
import java.time.LocalDateTime;

public class Loan extends Entity {
  private Book book;
  private String memberName;
  private LocalDateTime checkOut;
  private LocalDateTime checkIn;

  public Loan(Book book, String memberName) {
    super();
    validatedBook(book);
    this.book = book;
    this.memberName = memberName;
    this.checkOut = LocalDateTime.now();
    this.checkIn = null;
  }

  private void validatedBook(Book book) {
    if (book == null) {
      throw new IllegalArgumentException("Livro é obrigatório pro emprestimo!");
    }
  }

  public void returnedAt() {
    if (this.checkIn != null) {
      throw new IllegalStateException("Empréstimo já foi devolvido");
    }

    this.checkIn = LocalDateTime.now();
  }

  public Book getBook() {
    return book;
  }

  public String getMemberName() {
    return memberName;
  }

  public LocalDateTime getCheckOut() {
    return checkOut;
  }

  public LocalDateTime getCheckIn() {
    return checkIn;
  }
}
