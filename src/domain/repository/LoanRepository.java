package domain.repository;

import domain.entity.Loan;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LoanRepository {
  void create(Loan loan);

  Optional<Loan> findById(UUID id);

  List<Loan> findAll();

  void save(Loan loan);

  void delete(UUID id);
}
