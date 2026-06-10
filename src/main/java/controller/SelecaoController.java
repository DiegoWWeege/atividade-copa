package controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import model.SelecaoModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import repository.SelecaoRepository;

import java.util.List;

@RestController
@RequestMapping("/selecoes")
@RequiredArgsConstructor
public class SelecaoController {

    private final SelecaoRepository selecaoRepository;

    @GetMapping
    public List<SelecaoModel> listar() {
        return selecaoRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<SelecaoModel> cadastrar(@Valid @RequestBody SelecaoModel selecao){
        return ResponseEntity.status(201).body(selecaoRepository.save(selecao));
    }

    @GetMapping("/grupo")
    public List<SelecaoModel> listarPorGrupo() {
        return selecaoRepository.findAllOrderByGrupo();
    }

    @GetMapping("/limites")
    public List<SelecaoModel> listarNosLimites() {
        return selecaoRepository

                .findByJogadoresDisponiveisLessThanEqualOrJogadoresDisponiveisGreaterThanEqual(0
                        , 100);
    }

}
