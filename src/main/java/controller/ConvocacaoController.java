package controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import model.ConvocacaoModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.ConvocacaoService;

@RestController
@RequestMapping("/convocacoes")
@RequiredArgsConstructor
public class ConvocacaoController {

    private final ConvocacaoService convocacaoService;

    @PostMapping
    public ResponseEntity<ConvocacaoModel> registrar(@Valid @RequestBody ConvocacaoModel
                                                        convocacao) {
        return
                ResponseEntity.status(201).body(convocacaoService.registrar(convocacao));
    }
}
