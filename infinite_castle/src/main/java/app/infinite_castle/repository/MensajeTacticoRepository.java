package app.infinite_castle.repository;

import app.infinite_castle.model.MensajeTactico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MensajeTacticoRepository extends JpaRepository<MensajeTactico, Long> {
}