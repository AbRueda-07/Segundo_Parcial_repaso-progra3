package edu.umg.programacion3.repaso.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;



public class CategoriaRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede superar 100 caracteres")
    private String nombre;

    @Size(max = 255, message = "La descripción no puede superar 255 caracteres")
    private String descripcion;

    @NotBlank(message = "El estado es obligatorio")
    private String estado; // ACTIVA / INACTIVA
    
    // getters y setters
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
    
    public String getEstado() {
    	return estado;
    }
    
    public void setEstado(String estado) {
    	this.estado = estado;
    }
    
    
    
}