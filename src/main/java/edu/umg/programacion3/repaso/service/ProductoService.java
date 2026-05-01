package edu.umg.programacion3.repaso.service;

import edu.umg.programacion3.repaso.api.dto.AjusteStockRequest;
import edu.umg.programacion3.repaso.api.dto.ProductoRequest;
import edu.umg.programacion3.repaso.api.dto.ProductoResponse;
import edu.umg.programacion3.repaso.api.exception.RecursoNoEncontradoException;
import edu.umg.programacion3.repaso.domain.model.Producto;
import edu.umg.programacion3.repaso.persistence.MarcaRepository;
import edu.umg.programacion3.repaso.persistence.ProductoRepository;
import edu.umg.programacion3.repaso.persistence.CategoriaRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final MarcaRepository marcaRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(ProductoRepository productoRepository,MarcaRepository marcaRepository,CategoriaRepository categoriaRepository) {

    	this.productoRepository = productoRepository;
    	this.marcaRepository = marcaRepository;
    	this.categoriaRepository = categoriaRepository;
}
    
    public List<ProductoResponse> buscarPorNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProductoResponse> listarTodos() {
        return productoRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProductoResponse> listarPorMarca(Long marcaId) {

        if (!marcaRepository.existsById(marcaId)) {
            throw new RecursoNoEncontradoException("Marca no existe");
        }

        return productoRepository.findByMarcaIdOrderByNombreAsc(marcaId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductoResponse obtenerPorId(Long id) {
        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado"));

        return toResponse(p);
    }

    @Transactional
    public ProductoResponse crear(ProductoRequest request) {

        var marca = marcaRepository.findById(request.marcaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Marca no existe"));
        var categoria = categoriaRepository.findById(request.categoriaId())
        	    .orElseThrow(() -> new RecursoNoEncontradoException("Categoria no existe"));


        if (request.precioUnitario().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Precio debe ser mayor a 0");
        }

        if (request.stock() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Stock no puede ser negativo");
        }

        if (productoRepository.findBySku(request.sku()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "SKU ya existe");
        }

        Producto p = new Producto();
        p.setNombre(request.nombre());
        p.setSku(request.sku());
        p.setPrecioUnitario(request.precioUnitario());
        p.setStock(request.stock());
        p.setMarca(marca);
        p.setCategoria(categoria);

        return toResponse(productoRepository.save(p));
    }

    @Transactional
    public ProductoResponse actualizar(Long id, ProductoRequest request) {

        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado"));

        var marca = marcaRepository.findById(request.marcaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Marca no existe"));
        var categoria = categoriaRepository.findById(request.categoriaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoria no existe"));

        if (request.precioUnitario().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Precio debe ser mayor a 0");
        }

        if (request.stock() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Stock no puede ser negativo");
        }

        productoRepository.findBySku(request.sku())
                .ifPresent(prod -> {
                    if (!prod.getId().equals(id)) {
                        throw new ResponseStatusException(HttpStatus.CONFLICT, "SKU ya existe");
                    }
                });

        p.setNombre(request.nombre());
        p.setSku(request.sku());
        p.setPrecioUnitario(request.precioUnitario());
        p.setStock(request.stock());
        p.setMarca(marca);
        p.setCategoria(categoria);

        return toResponse(productoRepository.save(p));
    }

    @Transactional
    public void eliminar(Long id) {
        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado"));

        productoRepository.delete(p);
    }

    @Transactional
    public ProductoResponse ajustarStock(Long id, AjusteStockRequest request) {

        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado"));

        int nuevoStock = p.getStock() + request.delta();

        if (nuevoStock < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Stock no puede quedar negativo");
        }

        p.setStock(nuevoStock);

        return toResponse(productoRepository.save(p));
    }

    private ProductoResponse toResponse(Producto p) {
        return new ProductoResponse(
                p.getId(),
                p.getNombre(),
                p.getSku(),
                p.getPrecioUnitario(),
                p.getStock(),
                p.getMarca().getId(),
                p.getMarca().getNombre(),
                p.getCategoria().getId(),
                p.getCategoria().getNombre()
        );
    }
    
  
}