package com.ifba.themis.service;

import java.util.Map;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import com.ifba.themis.model.Endereco;

@Service
public class EnderecoService {

    private RestClient http = RestClient.create();

    // Recebe o GPS e devolve um Endereco preenchido (sem salvar) para o front mostrar no formulário.
    // Usa o serviço gratuito Nominatim (OpenStreetMap).
    @SuppressWarnings("unchecked")
    public Endereco buscarPorGps(double latitude, double longitude) {
        String url = "https://nominatim.openstreetmap.org/reverse?format=jsonv2&addressdetails=1"
                + "&lat=" + latitude + "&lon=" + longitude;

        Map<String, Object> json = http.get()
                .uri(url)
                .header("User-Agent", "themis-app")
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {});

        if (json == null || json.get("address") == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Endereço não encontrado para essa localização");
        }
        Map<String, Object> a = (Map<String, Object>) json.get("address");

        Endereco endereco = new Endereco();
        endereco.setLatitude(latitude);
        endereco.setLongitude(longitude);
        endereco.setEnderecoCompleto((String) json.get("display_name"));
        endereco.setLogradouro((String) a.get("road"));
        endereco.setNumero((String) a.get("house_number"));
        endereco.setBairro(pegar(a, "suburb", "neighbourhood"));
        endereco.setCidade(pegar(a, "city", "town", "village"));
        endereco.setEstado((String) a.get("state"));
        endereco.setPais((String) a.get("country"));
        endereco.setCep((String) a.get("postcode"));
        return endereco;
    }

    // devolve o primeiro campo que existir (o OpenStreetMap muda o nome conforme o lugar)
    private String pegar(Map<String, Object> dados, String... chaves) {
        for (String chave : chaves) {
            if (dados.get(chave) != null) {
                return (String) dados.get(chave);
            }
        }
        return null;
    }
}
