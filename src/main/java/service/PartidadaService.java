package service;

import lombok.RequiredArgsConstructor;
import model.PartidaModel;
import model.SelecaoModel;
import org.springframework.stereotype.Service;
import repository.PartidaRepository;
import repository.SelecaoRepository;

@Service
@RequiredArgsConstructor
public class PartidadaService {

    private final PartidaRepository partidaRepository;
    private final SelecaoRepository selecaoRepository;

    public PartidaModel registrar(PartidaModel partida){
        SelecaoModel selecao =
                selecaoRepository.findById(partida.getSelecao().getId())
                        .orElseThrow(() -> new RuntimeException
                                ("Seleção não encontrada!"));

        if (selecao.getJogadoresDisponiveis() < partida.getQuantidade()){
            throw new RuntimeException("Quantidade insdisponível de jogadores");
        }

        selecao.setJogadoresDisponiveis(selecao.getJogadoresDisponiveis() - partida.getQuantidade());

        selecaoRepository.save(selecao);
        partida.setSelecao(selecao);
        return partidaRepository.save(partida);
    }
}
