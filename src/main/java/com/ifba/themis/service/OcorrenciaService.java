package com.ifba.themis.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ifba.themis.model.Ocorrencia;
import com.ifba.themis.model.StatusOcorrencia;
import com.ifba.themis.repository.OcorrenciaRepository;

@Service
public class OcorrenciaService {

    @Autowired
    private OcorrenciaRepository repository;
    @Autowired
    private MedidaProtetivaService medidaService;

    public List<Ocorrencia> listar() {
        return repository.findAll();
    }

    public Ocorrencia buscar(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ocorrência não encontrada"));
    }

    public List<Ocorrencia> porVitima(int vitimaId) {
        return repository.findByVitimaId(vitimaId);
    }

    public List<Ocorrencia> porAgressor(int agressorId) {
        return repository.findByAgressorId(agressorId);
    }

    public List<Ocorrencia> porRonda(int rondaId) {
        return repository.findByRondaId(rondaId);
    }

    public List<Ocorrencia> porStatus(StatusOcorrencia status) {
        return repository.findByStatus(status);
    }

    public Ocorrencia salvar(Ocorrencia ocorrencia) {
        if (ocorrencia.getData_hora() == null) {
            ocorrencia.setData_hora(LocalDateTime.now());
        }
        Ocorrencia salva = repository.save(ocorrencia);

        // descumprimento: as medidas ativas da vítima passam a DESCUMPRIDA
        if (salva.getStatus() == StatusOcorrencia.DESCUMPRIMENTO && salva.getVitima() != null) {
            medidaService.marcarDescumprida(salva.getVitima().getId());
        }
        return salva;
    }

    public void deletar(int id) {
        repository.deleteById(id);
    }
}
