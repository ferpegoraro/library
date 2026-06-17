package domain.usecase;

import domain.entity.Book;
import domain.entity.Loan;
import domain.repository.BookRepository;
import domain.repository.LoanRepository;
import java.util.UUID;

public class LoanBookUseCase {
  private LoanRepository loanRepository;
  private BookRepository bookRepository;

  public LoanBookUseCase(LoanRepository loanRepository, BookRepository bookRepository) {
    this.loanRepository = loanRepository;
    this.bookRepository = bookRepository;
  }

  public Loan execute(UUID bookId, String memberName) {
    Book book =
        bookRepository
            .findById(bookId)
            .orElseThrow(() -> new IllegalArgumentException("Livro não encontrado!"));

    book.checkOut();

    Loan loan = new Loan(book, memberName);

    loanRepository.create(loan);
    bookRepository.save(book);

    return loan;
  }
}
