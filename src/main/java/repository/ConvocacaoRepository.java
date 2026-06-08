package repository;

import model.ConvocacaoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConvocacaoRepository extends JpaRepository<ConvocacaoModel, Long> {

}
