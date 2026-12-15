package com.ifba.themis.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ifba.themis.model.Ronda;
import com.ifba.themis.model.SituacaoRonda;
import com.ifba.themis.model.StatusMedida;
import com.ifba.themis.repository.MedidaProtetivaRepository;
import com.ifba.themis.repository.RondaRepository;

@Service
public class RelatorioService {

    @Autowired
    private RondaRepository rondaRepository;
    @Autowired
    private MedidaProtetivaRepository medidaRepository;

    // Quantidade de rondas, casos de descumprimento e situação das medidas
    public Map<String, Object> resumo() {
        Map<String, Object> resumo = new LinkedHashMap<>();
        resumo.put("totalRondas", rondaRepository.count());
        resumo.put("cumprimentos", rondaRepository.countBySituacao(SituacaoRonda.CUMPRIMENTO));
        resumo.put("descumprimentos", rondaRepository.countBySituacao(SituacaoRonda.DESCUMPRIMENTO));
        resumo.put("acompanhamentos", rondaRepository.countBySituacao(SituacaoRonda.ACOMPANHAMENTO));
        resumo.put("medidasAtivas", medidaRepository.countByStatus(StatusMedida.ATIVA));
        resumo.put("medidasVencidas", medidaRepository.countByStatus(StatusMedida.VENCIDA));
        resumo.put("medidasDescumpridas", medidaRepository.countByStatus(StatusMedida.DESCUMPRIDA));
        return resumo;
    }

    // Para cada região: quantas rondas e quantos descumprimentos
    public Map<String, Map<String, Long>> porRegiao() {
        Map<String, Map<String, Long>> regioes = new TreeMap<>();
        List<Ronda> rondas = rondaRepository.findAll();

        for (Ronda r : rondas) {
            String regiao = (r.getRegiao() == null) ? "Não informada" : r.getRegiao();

            Map<String, Long> dados = regioes.get(regiao);
            if (dados == null) {
                dados = new LinkedHashMap<>();
                dados.put("rondas", 0L);
                dados.put("descumprimentos", 0L);
                regioes.put(regiao, dados);
            }

            dados.put("rondas", dados.get("rondas") + 1);
            if (r.getSituacao() == SituacaoRonda.DESCUMPRIMENTO) {
                dados.put("descumprimentos", dados.get("descumprimentos") + 1);
            }
        }
        return regioes;
    }
}
