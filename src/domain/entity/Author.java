package domain.entity;

import core.domain.Entity;
import java.time.LocalDate;
import java.time.Period;

public class Author extends Entity {
  private String name;
  private LocalDate birthDate;

  public Author(String name, LocalDate birthDate) {
    super();
    validateName(name);
    validateBirthDate(birthDate);
    this.name = name;
    this.birthDate = birthDate;
  }

  private void validateName(String name) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("O nome não pode ser vazio!");
    }
  }

  private void validateBirthDate(LocalDate birthDate) {
    if (birthDate == null) {
      throw new IllegalArgumentException("Precisa ser uma data valida!");
    }

    int age = Period.between(birthDate, LocalDate.now()).getYears();

    if (age < 18) {
      throw new IllegalArgumentException("Author deve ter pelo menos 18 anos");
    }
  }

  public String getName() {
    return name;
  }

  public LocalDate getBirthDate() {
    return birthDate;
  }
}
