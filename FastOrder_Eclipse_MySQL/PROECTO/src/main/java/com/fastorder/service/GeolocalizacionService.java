package com.fastorder.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class GeolocalizacionService {

    private final RestClient restClient;

    public GeolocalizacionService() {
        this.restClient = RestClient.builder()
                .baseUrl("https://nominatim.openstreetmap.org")
                .defaultHeader(HttpHeaders.USER_AGENT, "FastOrder-Proyecto-Academico-Ecuador")
                .build();
    }

    @SuppressWarnings("unchecked")
    public BigDecimal[] obtenerCoordenadas(String direccion) {
        try {
            List<Map<String, Object>> respuesta = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/search")
                            .queryParam("q", direccion)
                            .queryParam("format", "json")
                            .queryParam("limit", 1)
                            .build())
                    .retrieve()
                    .body(List.class);

            if (respuesta == null || respuesta.isEmpty()) {
                return null;
            }

            Map<String, Object> resultado = respuesta.get(0);

            BigDecimal latitud = new BigDecimal(resultado.get("lat").toString());
            BigDecimal longitud = new BigDecimal(resultado.get("lon").toString());

            return new BigDecimal[] { latitud, longitud };

        } catch (Exception e) {
            return null;
        }
    }
}