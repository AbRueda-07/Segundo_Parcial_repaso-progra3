package edu.umg.programacion3.repaso.persistence;

import edu.umg.programacion3.repaso.domain.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

	boolean existsByMarcaId(Long marcaId);
	
    Optional<Producto> findBySku(String sku);

    List<Producto> findByMarcaIdOrderByNombreAsc(Long marcaId);
    
    List<Producto> findByNombreContainingIgnoreCase(String nombre);
}
