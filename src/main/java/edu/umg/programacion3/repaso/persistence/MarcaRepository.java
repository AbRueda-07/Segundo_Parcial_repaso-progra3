package edu.umg.programacion3.repaso.persistence;

import edu.umg.programacion3.repaso.domain.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MarcaRepository extends JpaRepository<Marca, Long> {

    Optional<Marca> findByNombreIgnoreCase(String nombre);

    List<Marca> findAllByOrderByNombreAsc();
}
