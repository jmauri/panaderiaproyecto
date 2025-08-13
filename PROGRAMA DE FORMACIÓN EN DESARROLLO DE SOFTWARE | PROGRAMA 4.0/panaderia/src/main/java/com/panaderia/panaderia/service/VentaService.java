package com.panaderia.panaderia.service;

import com.panaderia.panaderia.model.Inventario;
import com.panaderia.panaderia.model.Venta;
import com.panaderia.panaderia.repository.InventarioRepository;
import com.panaderia.panaderia.repository.VentaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class VentaService {

    private final VentaRepository ventaRepository;
    private final InventarioRepository inventarioRepository;

    public VentaService(VentaRepository ventaRepository, InventarioRepository inventarioRepository) {
        this.ventaRepository = ventaRepository;
        this.inventarioRepository = inventarioRepository;
    }

    public List<Venta> listarVenta() {
        return ventaRepository.findAll();
    }

    public Optional<Venta> obtenerVenta(Long id) {
        return ventaRepository.findById(id);
    }

    public Venta guardar(Venta venta) {
        // Buscar producto en inventario
        Optional<Inventario> productoOpt = inventarioRepository.findAll().stream()
                .filter(i -> i.getNombre().equalsIgnoreCase(venta.getProducto()) && i.getTipo().equalsIgnoreCase("PRODUCTO"))
                .findFirst();

        if (productoOpt.isEmpty()) {
            throw new RuntimeException("Producto no encontrado en inventario");
        }

        Inventario producto = productoOpt.get();

        // Validar stock
        if (producto.getCantidad() < venta.getCantidad()) {
            throw new RuntimeException("Cantidad insuficiente en inventario");
        }

        // Descontar del inventario
        producto.setCantidad(producto.getCantidad() - venta.getCantidad());
        inventarioRepository.save(producto);

        // Calcular total y guardar venta
        venta.setTotal(venta.getCantidad() * venta.getPrecioUnitario());
        venta.setFechaVenta(LocalDateTime.now());

        return ventaRepository.save(venta);
    }

    public Venta actualizar(Long id, Venta venta) {
        return ventaRepository.findById(id)
                .map(existing -> {
                    existing.setProducto(venta.getProducto());
                    existing.setCantidad(venta.getCantidad());
                    existing.setUnidadMedida(venta.getUnidadMedida());
                    existing.setPrecioUnitario(venta.getPrecioUnitario());
                    existing.setTotal(venta.getCantidad() * venta.getPrecioUnitario());
                    return ventaRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));
    }

    public void eliminar(Long id) {
        ventaRepository.deleteById(id);
    }
}