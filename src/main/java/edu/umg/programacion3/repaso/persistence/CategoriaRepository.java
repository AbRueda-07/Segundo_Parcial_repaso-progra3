package edu.umg.programacion3.repaso.persistence;

import edu.umg.programacion3.repaso.domain.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    Optional<Categoria> findByNombreIgnoreCase(String nombre);
    
    List<Categoria> findByEstadoIgnoreCase(String estado);
}