package service;

import lombok.RequiredArgsConstructor;
import model.ConvocacaoModel;
import model.SelecaoModel;
import org.springframework.stereotype.Service;
import repository.ConvocacaoRepository;
import repository.SelecaoRepository;

@Service
@RequiredArgsConstructor
public class ConvocacaoService {

    private final ConvocacaoRepository convocacaoRepository;
    private final SelecaoRepository selecaoRepository;

    public ConvocacaoModel registrar (ConvocacaoModel convocacao){
        SelecaoModel selecao =
                selecaoRepository.findById
                        (convocacao.getSelecao().getId()).orElseThrow
                        ( () -> new RuntimeException("Seleção não encontrada!"));
        Integer saldoAtual = selecao.getJogadoresDisponiveis();
        selecao.setJogadoresDisponiveis(saldoAtual + convocacao.getQuantidade());

        selecaoRepository.save(selecao);

        convocacao.setSelecao(selecao);

        return convocacaoRepository.save(convocacao);

    }
}
