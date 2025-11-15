package com.examenprueba.dto;

import com.examenprueba.model.Movimiento;
import java.time.LocalDate;

public class MovimientoDTO {

    private Integer movimiento_id;
    private ProductoDTO producto;
    private ProveedorDTO proveedor;
    private LocalDate fecha_compra;
    private LocalDate fecha_venta;

    public MovimientoDTO() {
    }

    public MovimientoDTO(Movimiento movimiento) {
        this.movimiento_id = movimiento.getMovimiento_id();
        if (movimiento.getProducto() != null) {
            this.producto = new ProductoDTO(movimiento.getProducto());
        }
        if (movimiento.getProveedor() != null) {
            this.proveedor = new ProveedorDTO(movimiento.getProveedor());
        }
        this.fecha_compra = movimiento.getFecha_compra();
        this.fecha_venta = movimiento.getFecha_venta();
    }

    // Getters and Setters
    public Integer getMovimiento_id() {
        return movimiento_id;
    }

    public void setMovimiento_id(Integer movimiento_id) {
        this.movimiento_id = movimiento_id;
    }

    public ProductoDTO getProducto() {
        return producto;
    }

    public void setProducto(ProductoDTO producto) {
        this.producto = producto;
    }

    public ProveedorDTO getProveedor() {
        return proveedor;
    }

    public void setProveedor(ProveedorDTO proveedor) {
        this.proveedor = proveedor;
    }

    public LocalDate getFecha_compra() {
        return fecha_compra;
    }

    public void setFecha_compra(LocalDate fecha_compra) {
        this.fecha_compra = fecha_compra;
    }

    public LocalDate getFecha_venta() {
        return fecha_venta;
    }

    public void setFecha_venta(LocalDate fecha_venta) {
        this.fecha_venta = fecha_venta;
    }
}
