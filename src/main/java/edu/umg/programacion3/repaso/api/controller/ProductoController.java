package edu.umg.programacion3.repaso.api.controller;

import edu.umg.programacion3.repaso.api.dto.AjusteStockRequest;
import edu.umg.programacion3.repaso.api.dto.ProductoRequest;
import edu.umg.programacion3.repaso.api.dto.ProductoResponse;
import edu.umg.programacion3.repaso.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
@Tag(name = "Productos", description = "Gestión de productos del catálogo")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // LISTAR y BUSCAR
    @GetMapping
    @Operation(summary = "Listar productos o buscar por nombre")
    public List<ProductoResponse> listar(
            @Parameter(
                description = "Texto para buscar productos por nombre",
                example = "zapato"
            )
            @RequestParam(required = false) String nombre) {

        if (nombre != null && !nombre.isBlank()) {
            return productoService.buscarPorNombre(nombre);
        }

        return productoService.listarTodos();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por ID")
    public ProductoResponse obtener(@PathVariable Long id) {
        return productoService.obtenerPorId(id);
    }

    @GetMapping("/marca/{marcaId}")
    @Operation(summary = "Listar productos por marca")
    public List<ProductoResponse> listarPorMarca(@PathVariable Long marcaId) {
        return productoService.listarPorMarca(marcaId);
    }

    @PostMapping
    @Operation(summary = "Crear producto")
    public ResponseEntity<ProductoResponse> crear(@Valid @RequestBody ProductoRequest request) {
        ProductoResponse creado = productoService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto")
    public ProductoResponse actualizar(@PathVariable Long id,
                                       @Valid @RequestBody ProductoRequest request) {
        return productoService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/stock")
    @Operation(summary = "Ajustar stock de producto")
    public ProductoResponse ajustarStock(@PathVariable Long id,
                                         @Valid @RequestBody AjusteStockRequest request) {
        return productoService.ajustarStock(id, request);
    }
}