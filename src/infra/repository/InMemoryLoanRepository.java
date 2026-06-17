package infra.repository;

import domain.entity.Loan;
import domain.repository.LoanRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class InMemoryLoanRepository implements LoanRepository {
  private List<Loan> itens = new ArrayList<>();

  @Override
  public void create(Loan loan) {
    this.itens.add(loan);
  }

  @Override
  public Optional<Loan> findById(UUID id) {
    for (Loan loan : this.itens) {
      if (loan.getId().equals(id)) {
        return Optional.of(loan);
      }
    }

    return Optional.empty();
  }

  @Override
  public List<Loan> findAll() {
    return this.itens;
  }

  @Override
  public void save(Loan loan) {
    for (int i = 0; i < itens.size(); i++) {
      if (itens.get(i).getId().equals(loan.getId())) {
        itens.set(i, loan);
        return;
      }
    }
  }

  @Override
  public void delete(UUID id) {
    itens.removeIf(loan -> loan.getId().equals(id));
  }
}
