package com.JuanD.GestionTareas.controller;

import com.JuanD.GestionTareas.dto.HttpGlobalResponse;
import com.JuanD.GestionTareas.dto.TareaRequestDTO;
import com.JuanD.GestionTareas.dto.TareaResponseDTO;
import com.JuanD.GestionTareas.enums.EstadoTarea;
import com.JuanD.GestionTareas.enums.PrioridadTarea;
import com.JuanD.GestionTareas.service.TareaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tareas")
@RequiredArgsConstructor
public class TareaController {

    private final TareaService tareaService;

    @GetMapping
    public ResponseEntity<HttpGlobalResponse<List<TareaResponseDTO>>> getAll() {
        List<TareaResponseDTO> tasks = tareaService.getAll();
        return ResponseEntity.ok(new HttpGlobalResponse<>(true, "Tareas recuperadas con éxito", tasks));
    }

    @GetMapping("/{id}")
    public ResponseEntity<HttpGlobalResponse<TareaResponseDTO>> getById(@PathVariable Long id) {
        TareaResponseDTO task = tareaService.getById(id);
        return ResponseEntity.ok(new HttpGlobalResponse<>(true, "Tarea encontrada", task));
    }

    @PostMapping
    public ResponseEntity<HttpGlobalResponse<TareaResponseDTO>> create(@Valid @RequestBody TareaRequestDTO dto) {
        TareaResponseDTO task = tareaService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new HttpGlobalResponse<>(true, "Tarea creada correctamente", task));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HttpGlobalResponse<TareaResponseDTO>> update(@PathVariable Long id,
            @Valid @RequestBody TareaRequestDTO dto) {
        TareaResponseDTO task = tareaService.update(id, dto);
        return ResponseEntity.ok(new HttpGlobalResponse<>(true, "Tarea actualizada correctamente", task));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<HttpGlobalResponse<TareaResponseDTO>> updateStatus(@PathVariable Long id,
            @RequestParam EstadoTarea estado) {
        TareaResponseDTO task = tareaService.updateStatus(id, estado);
        return ResponseEntity.ok(new HttpGlobalResponse<>(true, "Estado actualizado correctamente", task));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpGlobalResponse<Void>> delete(@PathVariable Long id) {
        tareaService.delete(id);
        return ResponseEntity.ok(new HttpGlobalResponse<>(true, "Tarea eliminada correctamente", null));
    }

    @GetMapping("/filtrar/estado")
    public ResponseEntity<HttpGlobalResponse<List<TareaResponseDTO>>> filterByStatus(@RequestParam EstadoTarea estado) {
        List<TareaResponseDTO> tasks = tareaService.filterByStatus(estado);
        return ResponseEntity.ok(new HttpGlobalResponse<>(true, "Tareas filtradas por estado", tasks));
    }

    @GetMapping("/filtrar/prioridad")
    public ResponseEntity<HttpGlobalResponse<List<TareaResponseDTO>>> filterByPriority(
            @RequestParam PrioridadTarea prioridad) {
        List<TareaResponseDTO> tasks = tareaService.filterByPriority(prioridad);
        return ResponseEntity.ok(new HttpGlobalResponse<>(true, "Tareas filtradas por prioridad", tasks));
    }

    @GetMapping("/buscar")
    public ResponseEntity<HttpGlobalResponse<List<TareaResponseDTO>>> search(@RequestParam String q) {
        List<TareaResponseDTO> tasks = tareaService.searchByTitle(q);
        return ResponseEntity.ok(new HttpGlobalResponse<>(true, "Resultados de búsqueda", tasks));
    }

    @GetMapping("/estadisticas")
    public ResponseEntity<HttpGlobalResponse<Map<String, Object>>> getStatistics() {
        Map<String, Object> statistics = tareaService.getStatistics();
        return ResponseEntity.ok(new HttpGlobalResponse<>(true, "Estadísticas recuperadas correctamente", statistics));
    }
}