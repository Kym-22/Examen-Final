package com.examenprueba.dto;

import com.examenprueba.model.Producto;
import java.math.BigDecimal;

public class ProductoDTO {

    private String sku;
    private String descripcion;
    private Integer cantidad;
    private BigDecimal precio;

    public ProductoDTO() {
    }

    public ProductoDTO(Producto producto) {
        this.sku = producto.getSku();
        this.descripcion = producto.getDescripcion();
        this.cantidad = producto.getCantidad();
        this.precio = producto.getPrecio();
    }

    // Getters and Setters
    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
}
