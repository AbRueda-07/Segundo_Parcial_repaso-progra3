package edu.umg.programacion3.repaso.api.dto;

public class CategoriaResponse {

    private Long id;
    private String nombre;
    private String descripcion;
    private String estado;

    public CategoriaResponse(Long id, String nombre, String descripcion, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }
    
    public String getEstado() {
    	return estado;
    	
    }
}