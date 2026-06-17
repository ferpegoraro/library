package domain.usecase;

import domain.entity.Book;
import domain.entity.Loan;
import domain.repository.BookRepository;
import domain.repository.LoanRepository;
import java.util.UUID;

public class ReturnLoanUseCase {
  private LoanRepository loanRepository;
  private BookRepository bookRepository;

  public ReturnLoanUseCase(LoanRepository loanRepository, BookRepository bookRepository) {
    this.loanRepository = loanRepository;
    this.bookRepository = bookRepository;
  }

  public Loan execute(UUID loanId) {
    Loan loan =
        loanRepository
            .findById(loanId)
            .orElseThrow(() -> new IllegalArgumentException("Empréstimo não encontrado!"));

    loan.returnedAt();

    Book book = loan.getBook();
    book.checkIn();

    loanRepository.save(loan);
    bookRepository.save(book);

    return loan;
  }
}
