package com.examenprueba.service;

import com.examenprueba.dto.MovimientoDTO;
import com.examenprueba.dto.ProductoDTO;
import com.examenprueba.dto.ProveedorDTO;
import com.examenprueba.model.Movimiento;
import com.examenprueba.model.Producto;
import com.examenprueba.model.Proveedor;
import com.examenprueba.repository.MovimientoRepository;
import com.examenprueba.repository.ProductoRepository;
import com.examenprueba.repository.ProveedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExamenService {

    private final ProveedorRepository proveedorRepository;
    private final ProductoRepository productoRepository;
    private final MovimientoRepository movimientoRepository;

    public ExamenService(ProveedorRepository proveedorRepository, ProductoRepository productoRepository, MovimientoRepository movimientoRepository) {
        this.proveedorRepository = proveedorRepository;
        this.productoRepository = productoRepository;
        this.movimientoRepository = movimientoRepository;
    }

    // Métodos para Proveedor
    public List<ProveedorDTO> getAllProveedores() {
        return proveedorRepository.findAll().stream()
                .map(ProveedorDTO::new)
                .collect(Collectors.toList());
    }

    public ProveedorDTO getProveedorById(Integer id) {
        return proveedorRepository.findById(id)
                .map(ProveedorDTO::new)
                .orElse(null);
    }

    public ProveedorDTO createProveedor(ProveedorDTO proveedorDTO) {
        Proveedor proveedor = new Proveedor();
        proveedor.setProveedor_id(proveedorDTO.getProveedor_id());
        proveedor.setNombre(proveedorDTO.getNombre());
        proveedor.setApellido(proveedorDTO.getApellido());
        proveedor.setTelefono(proveedorDTO.getTelefono());
        Proveedor savedProveedor = proveedorRepository.save(proveedor);
        return new ProveedorDTO(savedProveedor);
    }

    // Métodos para Producto
    public List<ProductoDTO> getAllProductos() {
        return productoRepository.findAll().stream()
                .map(ProductoDTO::new)
                .collect(Collectors.toList());
    }

    public ProductoDTO getProductoBySku(String sku) {
        return productoRepository.findById(sku)
                .map(ProductoDTO::new)
                .orElse(null);
    }

    public ProductoDTO createProducto(ProductoDTO productoDTO) {
        Producto producto = new Producto();
        producto.setSku(productoDTO.getSku());
        producto.setDescripcion(productoDTO.getDescripcion());
        producto.setCantidad(productoDTO.getCantidad());
        producto.setPrecio(productoDTO.getPrecio());
        Producto savedProducto = productoRepository.save(producto);
        return new ProductoDTO(savedProducto);
    }

    // Métodos para Movimiento
    public List<MovimientoDTO> getAllMovimientos() {
        return movimientoRepository.findAll().stream()
                .map(MovimientoDTO::new)
                .collect(Collectors.toList());
    }

    public MovimientoDTO getMovimientoById(Integer id) {
        return movimientoRepository.findById(id)
                .map(MovimientoDTO::new)
                .orElse(null);
    }

    public MovimientoDTO createMovimiento(MovimientoDTO movimientoDTO) {
        Movimiento movimiento = new Movimiento();
        movimiento.setMovimiento_id(movimientoDTO.getMovimiento_id());
        movimiento.setFecha_compra(movimientoDTO.getFecha_compra());
        movimiento.setFecha_venta(movimientoDTO.getFecha_venta());

        if (movimientoDTO.getProducto() != null) {
            productoRepository.findById(movimientoDTO.getProducto().getSku()).ifPresent(movimiento::setProducto);
        }
        if (movimientoDTO.getProveedor() != null) {
            proveedorRepository.findById(movimientoDTO.getProveedor().getProveedor_id()).ifPresent(movimiento::setProveedor);
        }

        Movimiento savedMovimiento = movimientoRepository.save(movimiento);
        return new MovimientoDTO(savedMovimiento);
    }
}
