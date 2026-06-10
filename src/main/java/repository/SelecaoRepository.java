package repository;

import model.SelecaoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SelecaoRepository extends JpaRepository<SelecaoModel, Long> {
    @Query("SELECT s FROM Selecao s ORDER BY s.grupo ASC, s.nome ASC")
    List<SelecaoModel> findAllOrderByGrupo();

    List<SelecaoModel>
    findByJogadoresDisponiveisLessThanEqualOrJogadoresDisponiveisGreaterThanEqual(
            Integer min, Integer max);
}
