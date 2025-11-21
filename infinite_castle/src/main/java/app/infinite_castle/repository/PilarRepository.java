package app.infinite_castle.repository;

import app.infinite_castle.model.Pilar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PilarRepository extends JpaRepository<Pilar, Long> {
}