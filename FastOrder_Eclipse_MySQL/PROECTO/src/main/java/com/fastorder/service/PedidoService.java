package com.fastorder.service;

import com.fastorder.model.Cliente;
import com.fastorder.model.DetallePedido;
import com.fastorder.model.Pedido;
import com.fastorder.model.Producto;
import com.fastorder.repository.ClienteRepository;
import com.fastorder.repository.PedidoRepository;
import com.fastorder.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;

    public PedidoService(PedidoRepository pedidoRepository, ClienteRepository clienteRepository, ProductoRepository productoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.productoRepository = productoRepository;
    }

    public List<Pedido> listar() { return pedidoRepository.findAll(); }

    public Pedido guardar(Pedido pedido) {
        if (pedido.getCliente() == null || pedido.getCliente().getIdCliente() == null) return null;

        Cliente cliente = clienteRepository.findById(pedido.getCliente().getIdCliente()).orElse(null);
        if (cliente == null) return null;

        pedido.setCliente(cliente);
        pedido.setFechaPedido(LocalDateTime.now());
        pedido.setEstado("PENDIENTE");

        BigDecimal total = BigDecimal.ZERO;

        if (pedido.getDetalles() != null) {
            for (DetallePedido detalle : pedido.getDetalles()) {
                if (detalle.getProducto() == null || detalle.getProducto().getIdProducto() == null) return null;

                Producto producto = productoRepository.findById(detalle.getProducto().getIdProducto()).orElse(null);
                if (producto == null) return null;

                if (producto.getStock() == null || producto.getStock() < detalle.getCantidad()) {
                    return null;
                }

                producto.setStock(producto.getStock() - detalle.getCantidad());
                productoRepository.save(producto);

                BigDecimal precioUnitario = producto.getPrecio();
                BigDecimal subtotal = precioUnitario.multiply(BigDecimal.valueOf(detalle.getCantidad()));

                detalle.setPedido(pedido);
                detalle.setProducto(producto);
                detalle.setPrecioUnitario(precioUnitario);
                detalle.setSubtotal(subtotal);

                total = total.add(subtotal);
            }
        }

        pedido.setTotal(total);
        return pedidoRepository.save(pedido);
    }

    public Pedido buscarPorId(Integer id) { return pedidoRepository.findById(id).orElse(null); }

    public Pedido actualizarEstado(Integer id, String estado) {
        Pedido pedido = buscarPorId(id);
        if (pedido == null) return null;
        pedido.setEstado(estado);
        return pedidoRepository.save(pedido);
    }

    public boolean eliminar(Integer id) {
        if (!pedidoRepository.existsById(id)) return false;
        pedidoRepository.deleteById(id);
        return true;
    }
}
