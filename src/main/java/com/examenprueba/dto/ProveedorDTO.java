package com.examenprueba.dto;

import com.examenprueba.model.Proveedor;

public class ProveedorDTO {

    private Integer proveedor_id;
    private String nombre;
    private String apellido;
    private String telefono;

    public ProveedorDTO() {
    }

    public ProveedorDTO(Proveedor proveedor) {
        this.proveedor_id = proveedor.getProveedor_id();
        this.nombre = proveedor.getNombre();
        this.apellido = proveedor.getApellido();
        this.telefono = proveedor.getTelefono();
    }

    // Getters and Setters
    public Integer getProveedor_id() {
        return proveedor_id;
    }

    public void setProveedor_id(Integer proveedor_id) {
        this.proveedor_id = proveedor_id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
