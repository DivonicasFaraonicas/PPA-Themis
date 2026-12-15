package com.ifba.themis.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ifba.themis.model.Ronda;
import com.ifba.themis.model.SituacaoRonda;
import com.ifba.themis.model.Vitima;
import com.ifba.themis.repository.RondaRepository;

@Service
public class RondaService {

    @Autowired
    private RondaRepository repository;
    @Autowired
    private MedidaProtetivaService medidaService;

    public List<Ronda> listar() {
        return repository.findAll();
    }

    public Ronda buscar(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ronda não encontrada"));
    }

    public List<Ronda> porSituacao(SituacaoRonda situacao) {
        return repository.findBySituacao(situacao);
    }

    public Ronda salvar(Ronda ronda) {
        // se o agente não informar a data/hora, usa o momento atual (agiliza o preenchimento em campo)
        if (ronda.getData_hora() == null) {
            ronda.setData_hora(LocalDateTime.now());
        }
        Ronda salva = repository.save(ronda);

        // descumprimento: as medidas ativas das vítimas da ronda passam a DESCUMPRIDA
        if (salva.getSituacao() == SituacaoRonda.DESCUMPRIMENTO && salva.getVitimas() != null) {
            for (Vitima v : salva.getVitimas()) {
                medidaService.marcarDescumprida(v.getId());
            }
        }
        return salva;
    }

    public void deletar(int id) {
        repository.deleteById(id);
    }
}
