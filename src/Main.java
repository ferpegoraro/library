import domain.entity.Book;
import domain.entity.Loan;
import domain.repository.BookRepository;
import domain.repository.LoanRepository;
import domain.usecase.FetchBooksUseCase;
import domain.usecase.LoanBookUseCase;
import infra.repository.InMemoryBookRepository;
import infra.repository.InMemoryLoanRepository;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class Main {
  public static void main(String[] args) {
    BookRepository bookRepository = new InMemoryBookRepository();
    LoanRepository loanRepository = new InMemoryLoanRepository();

    FetchBooksUseCase fetchBooksUseCase = new FetchBooksUseCase(bookRepository);
    LoanBookUseCase loanBookUseCase = new LoanBookUseCase(loanRepository, bookRepository);

    bookRepository.create(new Book("O Senhor dos Anéis", "Tolkien"));
    bookRepository.create(new Book("1984", "Orwell"));
    bookRepository.create(new Book("Duna", "Herbert"));
    bookRepository.create(new Book("O Guia do Mochileiro das Galáxias", "Adams"));

    Scanner scanner = new Scanner((System.in));

    while (true) {
      System.out.println("Olá, você gostaria de ver os livros disponíveis?: [S/N]");
      String answer = scanner.nextLine();

      if (answer.equalsIgnoreCase("N")) {
        System.out.println("Obrigado, até uma proxima!");
        break;
      }

      List<Book> books = fetchBooksUseCase.execute();

      System.out.println("\n--- Livros disponíveis ---");
      for (Book book : books) {
        System.out.println(book.getId() + " - " + book.getTitle());
      }
      System.out.println("--------------------------\n");

      System.out.println("Para alugar um livro, por favor selecione o ID e diga seu nome.");

      System.out.println("Nome: ");
      String name = scanner.nextLine();
      System.out.println("\nID: ");
      String _id = scanner.nextLine();

      try {
        Loan loan = loanBookUseCase.execute(UUID.fromString(_id), name);
        System.out.println("Livro emprestado com sucesso para: " + loan.getMemberName());
        System.out.println("Obrigado, até uma próxima! 👋");
        break;
      } catch (Exception e) {
        System.out.println("Erro: " + e.getMessage());
      }
    }
  }
}
