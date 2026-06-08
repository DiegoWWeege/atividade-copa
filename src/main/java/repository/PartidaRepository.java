package repository;

import model.PartidaModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PartidaRepository extends JpaRepository<PartidaModel, Long> {
}
