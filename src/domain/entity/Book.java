package domain.entity;

import core.domain.Entity;
import java.time.LocalDateTime;

public class Book extends Entity {
  private String title;
  private String author;
  private BookStatus status;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;

  public enum BookStatus {
    AVAILABLE,
    LOANED
  }

  public Book(String title, String author) {
    super();
    this.title = title;
    this.author = author;
    this.status = BookStatus.AVAILABLE;
    this.createdAt = LocalDateTime.now();
    this.updatedAt = LocalDateTime.now();
  }

  public void checkOut() {
    if (status == BookStatus.LOANED) {
      throw new IllegalStateException("Livro já esta emprestado");
    }

    status = BookStatus.LOANED;

    touch();
  }

  public void checkIn() {
    if (status == BookStatus.AVAILABLE) {
      throw new IllegalStateException("O livro ainda esta disponível, não é possivel devolve-lo");
    }

    this.status = BookStatus.AVAILABLE;

    touch();
  }

  public String getTitle() {
    return title;
  }

  public String getAuthor() {
    return author;
  }

  public BookStatus getStatus() {
    return status;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public LocalDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void touch() {
    this.updatedAt = LocalDateTime.now();
  }
}
