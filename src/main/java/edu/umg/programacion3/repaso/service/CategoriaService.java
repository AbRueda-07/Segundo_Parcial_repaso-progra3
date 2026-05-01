package edu.umg.programacion3.repaso.service;

import edu.umg.programacion3.repaso.api.dto.CategoriaRequest;
import edu.umg.programacion3.repaso.api.dto.CategoriaResponse;
import edu.umg.programacion3.repaso.domain.model.Categoria;
import edu.umg.programacion3.repaso.persistence.CategoriaRepository;
import edu.umg.programacion3.repaso.api.exception.RecursoNoEncontradoException;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<CategoriaResponse> listarTodas() {
    	
        return categoriaRepository.findAll()
                .stream()
                .map(c -> new CategoriaResponse(
                        c.getId(),
                        c.getNombre(),
                        c.getDescripcion(),
                        c.getEstado()
                ))
                .collect(Collectors.toList());
    }

    public CategoriaResponse obtenerPorId(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Categoría no encontrada con id: " + id
                ));

        return new CategoriaResponse(
                categoria.getId(),
                categoria.getNombre(),
                categoria.getDescripcion(),
                categoria.getEstado()
        );
    }

    public List<CategoriaResponse> listar(String estado) {

        List<Categoria> categorias;

        if (estado != null) {
            categorias = categoriaRepository.findByEstadoIgnoreCase(estado);
        } else {
            categorias = categoriaRepository.findAll();
        }

        return categorias.stream()
                .map(c -> new CategoriaResponse(
                        c.getId(),
                        c.getNombre(),
                        c.getDescripcion(),
                        c.getEstado()
                ))
                .toList();
    }
    
    public CategoriaResponse crear(CategoriaRequest request) {

        String nombre = request.getNombre().trim();
        String estado = request.getEstado() != null ? request.getEstado().trim() : "";

        if (nombre.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre no puede estar vacío");
        }

        if (estado.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El estado es obligatorio");
        }

        if (!estado.equalsIgnoreCase("ACTIVA") && !estado.equalsIgnoreCase("INACTIVA")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Estado inválido");
        }

        categoriaRepository.findByNombreIgnoreCase(nombre)
                .ifPresent(c -> {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT,
                            "Ya existe una categoría con el nombre: " + nombre
                    );
                });

        Categoria categoria = new Categoria();
        categoria.setNombre(nombre);
        categoria.setDescripcion(request.getDescripcion());
        categoria.setEstado(estado.toUpperCase()); 

        Categoria guardada = categoriaRepository.save(categoria);

        return new CategoriaResponse(
                guardada.getId(),
                guardada.getNombre(),
                guardada.getDescripcion(),
                guardada.getEstado()
        );
    }

    public CategoriaResponse actualizar(Long id, CategoriaRequest request) {

        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Categoría no encontrada con id: " + id
                ));

        String nombre = request.getNombre().trim();
        String estado = request.getEstado() != null ? request.getEstado().trim() : "";

        if (nombre.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre no puede estar vacío");
        }

        if (estado.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El estado es obligatorio");
        }

        if (!estado.equalsIgnoreCase("ACTIVA") && !estado.equalsIgnoreCase("INACTIVA")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Estado inválido");
        }

        categoriaRepository.findByNombreIgnoreCase(nombre)
                .ifPresent(c -> {
                    if (!c.getId().equals(id)) {
                        throw new ResponseStatusException(
                                HttpStatus.CONFLICT,
                                "Ya existe una categoría con el nombre: " + nombre
                        );
                    }
                });

        categoria.setNombre(nombre);
        categoria.setDescripcion(request.getDescripcion());
        categoria.setEstado(estado.toUpperCase()); 

        Categoria actualizada = categoriaRepository.save(categoria);

        return new CategoriaResponse(
                actualizada.getId(),
                actualizada.getNombre(),
                actualizada.getDescripcion(),
                actualizada.getEstado()
        );
    }

    public void eliminar(Long id) {

        // Este se usa eliminación física porque no hay dependencias que lo impidan
      
    	Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Categoría no encontrada con id: " + id
                ));

        categoriaRepository.delete(categoria);
    }
}