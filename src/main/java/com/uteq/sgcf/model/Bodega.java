
package com.uteq.sgcf.model;

public class Bodega {

    private Long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private String direccion;
    private String ciudad;
    private String responsable;
    private String telefono;
    private Double capacidadM2;
    private String estado;
    private Boolean principal;

    // Default constructor
    public Bodega() {
    }

    // Parameterized constructor
    public Bodega(Long id, String codigo, String nombre,
                  String descripcion, String direccion,
                  String ciudad, String responsable,
                  String telefono, Double capacidadM2,
                  String estado, Boolean principal) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.responsable = responsable;
        this.telefono = telefono;
        this.capacidadM2 = capacidadM2;
        this.estado = estado;
        this.principal = principal;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Double getCapacidadM2() {
        return capacidadM2;
    }

    public void setCapacidadM2(Double capacidadM2) {
        this.capacidadM2 = capacidadM2;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Boolean getPrincipal() {
        return principal;
    }

    public void setPrincipal(Boolean principal) {
        this.principal = principal;
    }
}
