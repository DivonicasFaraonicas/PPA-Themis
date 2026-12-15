package com.ifba.themis.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ifba.themis.model.MedidaProtetiva;
import com.ifba.themis.model.StatusMedida;
import com.ifba.themis.repository.MedidaProtetivaRepository;

@Service
public class MedidaProtetivaService {

    @Autowired
    private MedidaProtetivaRepository repository;

    public List<MedidaProtetiva> listar() {
        atualizarVencidas();
        return repository.findAll();
    }

    public MedidaProtetiva buscar(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Medida protetiva não encontrada"));
    }

    public List<MedidaProtetiva> porVitima(int vitimaId) {
        atualizarVencidas();
        return repository.findByVitimaId(vitimaId);
    }

    public List<MedidaProtetiva> porAgressor(int agressorId) {
        atualizarVencidas();
        return repository.findByAgressorId(agressorId);
    }

    public MedidaProtetiva salvar(MedidaProtetiva medida) {
        return repository.save(medida);
    }

    public void deletar(int id) {
        repository.deleteById(id);
    }

    // Alertas: medidas que vencem nos próximos "dias" dias + medidas já descumpridas
    public Map<String, Object> alertas(int dias) {
        atualizarVencidas();
        LocalDate limite = LocalDate.now().plusDays(dias);

        List<MedidaProtetiva> vencendo = new ArrayList<>();
        for (MedidaProtetiva m : repository.findByStatus(StatusMedida.ATIVA)) {
            if (!m.getDataVencimento().isAfter(limite)) {
                vencendo.add(m);
            }
        }

        Map<String, Object> alertas = new LinkedHashMap<>();
        alertas.put("vencendo", vencendo);
        alertas.put("descumpridas", repository.findByStatus(StatusMedida.DESCUMPRIDA));
        return alertas;
    }

    // Chamado quando uma ronda/ocorrência registra descumprimento
    public void marcarDescumprida(int vitimaId) {
        for (MedidaProtetiva m : repository.findByVitimaId(vitimaId)) {
            if (m.getStatus() == StatusMedida.ATIVA) {
                m.setStatus(StatusMedida.DESCUMPRIDA);
                repository.save(m);
            }
        }
    }

    // Medida ativa com data de vencimento no passado vira VENCIDA
    private void atualizarVencidas() {
        for (MedidaProtetiva m : repository.findByStatus(StatusMedida.ATIVA)) {
            if (m.getDataVencimento().isBefore(LocalDate.now())) {
                m.setStatus(StatusMedida.VENCIDA);
                repository.save(m);
            }
        }
    }
}
