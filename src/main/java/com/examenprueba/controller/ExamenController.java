package com.examenprueba.controller;

import com.examenprueba.dto.MovimientoDTO;
import com.examenprueba.dto.ProductoDTO;
import com.examenprueba.dto.ProveedorDTO;
import com.examenprueba.service.ExamenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ExamenController {

    private final ExamenService examenService;

    public ExamenController(ExamenService examenService) {
        this.examenService = examenService;
    }

    // Endpoints para Proveedor
    @GetMapping("/proveedores")
    public ResponseEntity<List<ProveedorDTO>> getAllProveedores() {
        return ResponseEntity.ok(examenService.getAllProveedores());
    }

    @GetMapping("/proveedores/{id}")
    public ResponseEntity<ProveedorDTO> getProveedorById(@PathVariable Integer id) {
        ProveedorDTO proveedor = examenService.getProveedorById(id);
        return proveedor != null ? ResponseEntity.ok(proveedor) : ResponseEntity.notFound().build();
    }

    @PostMapping("/proveedores")
    public ResponseEntity<ProveedorDTO> createProveedor(@RequestBody ProveedorDTO proveedorDTO) {
        return ResponseEntity.ok(examenService.createProveedor(proveedorDTO));
    }

    // Endpoints para Producto
    @GetMapping("/productos")
    public ResponseEntity<List<ProductoDTO>> getAllProductos() {
        return ResponseEntity.ok(examenService.getAllProductos());
    }

    @GetMapping("/productos/{sku}")
    public ResponseEntity<ProductoDTO> getProductoBySku(@PathVariable String sku) {
        ProductoDTO producto = examenService.getProductoBySku(sku);
        return producto != null ? ResponseEntity.ok(producto) : ResponseEntity.notFound().build();
    }

    @PostMapping("/productos")
    public ResponseEntity<ProductoDTO> createProducto(@RequestBody ProductoDTO productoDTO) {
        return ResponseEntity.ok(examenService.createProducto(productoDTO));
    }

    // Endpoints para Movimiento
    @GetMapping("/movimientos")
    public ResponseEntity<List<MovimientoDTO>> getAllMovimientos() {
        return ResponseEntity.ok(examenService.getAllMovimientos());
    }

    @GetMapping("/movimientos/{id}")
    public ResponseEntity<MovimientoDTO> getMovimientoById(@PathVariable Integer id) {
        MovimientoDTO movimiento = examenService.getMovimientoById(id);
        return movimiento != null ? ResponseEntity.ok(movimiento) : ResponseEntity.notFound().build();
    }

    @PostMapping("/movimientos")
    public ResponseEntity<MovimientoDTO> createMovimiento(@RequestBody MovimientoDTO movimientoDTO) {
        return ResponseEntity.ok(examenService.createMovimiento(movimientoDTO));
    }
}
