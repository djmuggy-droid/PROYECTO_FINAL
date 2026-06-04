package com.fastorder.controller;

import com.fastorder.service.GeolocalizacionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/geolocalizacion")
@CrossOrigin(origins = "*")
public class GeolocalizacionController {

    private final GeolocalizacionService geolocalizacionService;

    public GeolocalizacionController(GeolocalizacionService geolocalizacionService) {
        this.geolocalizacionService = geolocalizacionService;
    }

    @GetMapping
    public ResponseEntity<?> obtenerCoordenadas(@RequestParam String direccion) {
        BigDecimal[] coordenadas = geolocalizacionService.obtenerCoordenadas(direccion);

        if (coordenadas == null) {
            return ResponseEntity.badRequest().body("No se pudo encontrar la direccion indicada");
        }

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("direccion", direccion);
        respuesta.put("latitud", coordenadas[0]);
        respuesta.put("longitud", coordenadas[1]);

        return ResponseEntity.ok(respuesta);
    }
}
