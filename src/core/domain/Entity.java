package core.domain;

import java.util.UUID;

public abstract class Entity {
  protected final UUID id;

  protected Entity() {
    this.id = UUID.randomUUID();
  }

  protected Entity(UUID id) {
    this.id = id != null ? id : UUID.randomUUID();
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((id == null) ? 0 : id.hashCode());
    return result;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null) return false;
    if (getClass() != obj.getClass()) return false;
    Entity other = (Entity) obj;
    if (id == null) {
      if (other.id != null) return false;
    } else if (!id.equals(other.id)) return false;
    return true;
  }

  public UUID getId() {
    return id;
  }
}
