package com.fastorder.service;

import com.fastorder.model.Cliente;
import com.fastorder.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final GeolocalizacionService geolocalizacionService;

    public ClienteService(ClienteRepository clienteRepository, GeolocalizacionService geolocalizacionService) {
        this.clienteRepository = clienteRepository;
        this.geolocalizacionService = geolocalizacionService;
    }

    public List<Cliente> listar() { return clienteRepository.findAll(); }

    public Cliente guardar(Cliente cliente) {
        completarCoordenadas(cliente);
        return clienteRepository.save(cliente);
    }

    public Cliente buscarPorId(Integer id) { return clienteRepository.findById(id).orElse(null); }

    public Cliente actualizar(Integer id, Cliente cliente) {
        Cliente existente = buscarPorId(id);
        if (existente == null) return null;

        existente.setNombre(cliente.getNombre());
        existente.setTelefono(cliente.getTelefono());
        existente.setCorreo(cliente.getCorreo());
        existente.setDireccion(cliente.getDireccion());
        completarCoordenadas(existente);

        return clienteRepository.save(existente);
    }

    public boolean eliminar(Integer id) {
        if (!clienteRepository.existsById(id)) return false;
        clienteRepository.deleteById(id);
        return true;
    }

    private void completarCoordenadas(Cliente cliente) {
        if (cliente.getDireccion() != null && !cliente.getDireccion().isBlank()) {
            BigDecimal[] coordenadas = geolocalizacionService.obtenerCoordenadas(cliente.getDireccion());
            if (coordenadas != null) {
                cliente.setLatitud(coordenadas[0]);
                cliente.setLongitud(coordenadas[1]);
            }
        }
    }
}
