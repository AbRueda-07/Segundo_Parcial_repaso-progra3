package edu.umg.programacion3.repaso.api.controller;

import edu.umg.programacion3.repaso.api.dto.MarcaRequest;
import edu.umg.programacion3.repaso.api.dto.MarcaResponse;
import edu.umg.programacion3.repaso.service.MarcaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/marcas")
@Tag(name = "Marcas", description = "Gestión de marcas de productos")
public class MarcaController {

    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    @GetMapping
    @Operation(summary = "Listar todas las marcas")
    public List<MarcaResponse> listar() {
        return marcaService.listarTodas();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener marca por ID")
    public MarcaResponse obtener(@PathVariable Long id) {
        return marcaService.obtenerPorId(id);
    }

    @PostMapping
    @Operation(summary = "Crear nueva marca")
    public ResponseEntity<MarcaResponse> crear(@Valid @RequestBody MarcaRequest request) {
        MarcaResponse creada = marcaService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar marca")
    public ResponseEntity<MarcaResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody MarcaRequest request) {

        MarcaResponse response = marcaService.actualizar(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar marca")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        marcaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}