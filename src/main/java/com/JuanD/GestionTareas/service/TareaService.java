package com.JuanD.GestionTareas.service;

import com.JuanD.GestionTareas.dto.TareaRequestDTO;
import com.JuanD.GestionTareas.dto.TareaResponseDTO;
import com.JuanD.GestionTareas.enums.EstadoTarea;
import com.JuanD.GestionTareas.enums.PrioridadTarea;
import com.JuanD.GestionTareas.exception.InvalidStatusTransitionException;
import com.JuanD.GestionTareas.exception.TareaNotFoundException;
import com.JuanD.GestionTareas.model.Tarea;
import com.JuanD.GestionTareas.repository.TareaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TareaService {

    private final TareaRepository tareaRepository;

    public List<TareaResponseDTO> getAll() {
        List<Tarea> tasks = tareaRepository.findAll();
        List<TareaResponseDTO> result = new ArrayList<>();
        for (Tarea task : tasks) {
            result.add(new TareaResponseDTO(
                task.getId(), 
                task.getTitulo(),
                task.getDescripcion(),
                task.getEstado(), 
                task.getPrioridad(),
                task.getFechaCreacion(),
                task.getFechaActualizacion()
            ));
        }
        return result;
    }

    public TareaResponseDTO getById(Long id) {
        Tarea task = tareaRepository.findById(id)
                .orElseThrow(() -> new TareaNotFoundException(id));
        return new TareaResponseDTO(
            task.getId(), 
            task.getTitulo(),
            task.getDescripcion(),
            task.getEstado(), 
            task.getPrioridad(),
            task.getFechaCreacion(), 
            task.getFechaActualizacion()
        );
    }

    public TareaResponseDTO create(TareaRequestDTO dto) {
        Tarea task = new Tarea();
        task.setTitulo(dto.getTitulo());
        task.setDescripcion(dto.getDescripcion());
        task.setPrioridad(dto.getPrioridad());
        Tarea saved = tareaRepository.save(task);
        return new TareaResponseDTO(
            saved.getId(), saved.getTitulo(), saved.getDescripcion(),
            saved.getEstado(), saved.getPrioridad(),
            saved.getFechaCreacion(), saved.getFechaActualizacion()
        );
    }

    public TareaResponseDTO update(Long id, TareaRequestDTO dto) {
        Tarea task = tareaRepository.findById(id)
                .orElseThrow(() -> new TareaNotFoundException(id));
        task.setTitulo(dto.getTitulo());
        task.setDescripcion(dto.getDescripcion());
        task.setPrioridad(dto.getPrioridad());
        Tarea saved = tareaRepository.save(task);
        return new TareaResponseDTO(
            saved.getId(), saved.getTitulo(), saved.getDescripcion(),
            saved.getEstado(), saved.getPrioridad(),
            saved.getFechaCreacion(), saved.getFechaActualizacion()
        );
    }

    public TareaResponseDTO updateStatus(Long id, EstadoTarea newStatus) {
        Tarea task = tareaRepository.findById(id)
                .orElseThrow(() -> new TareaNotFoundException(id));

        if (task.getEstado() == EstadoTarea.CANCELADA) {
            throw new InvalidStatusTransitionException("A CANCELLED task cannot change its status");
        }
        if (task.getEstado() == EstadoTarea.COMPLETADA &&
           (newStatus == EstadoTarea.PENDIENTE || newStatus == EstadoTarea.EN_PROGRESO)) {
            throw new RuntimeException("A COMPLETED task cannot go back to PENDING or IN_PROGRESS");
        }

        task.setEstado(newStatus);
        Tarea saved = tareaRepository.save(task);
        return new TareaResponseDTO(
            saved.getId(), saved.getTitulo(), saved.getDescripcion(),
            saved.getEstado(), saved.getPrioridad(),
            saved.getFechaCreacion(), saved.getFechaActualizacion()
        );
    }

    public void delete(Long id) {
        Tarea task = tareaRepository.findById(id)
                .orElseThrow(() -> new TareaNotFoundException(id));
        tareaRepository.delete(task);
    }

    public List<TareaResponseDTO> filterByStatus(EstadoTarea status) {
        List<Tarea> tasks = tareaRepository.findByEstado(status);
        List<TareaResponseDTO> result = new ArrayList<>();
        for (Tarea task : tasks) {
            result.add(new TareaResponseDTO(
                task.getId(), task.getTitulo(), task.getDescripcion(),
                task.getEstado(), task.getPrioridad(),
                task.getFechaCreacion(), task.getFechaActualizacion()
            ));
        }
        return result;
    }

    public List<TareaResponseDTO> filterByPriority(PrioridadTarea priority) {
        List<Tarea> tasks = tareaRepository.findByPrioridad(priority);
        List<TareaResponseDTO> result = new ArrayList<>();
        for (Tarea task : tasks) {
            result.add(new TareaResponseDTO(
                task.getId(), task.getTitulo(), task.getDescripcion(),
                task.getEstado(), task.getPrioridad(),
                task.getFechaCreacion(), task.getFechaActualizacion()
            ));
        }
        return result;
    }

    public List<TareaResponseDTO> searchByTitle(String q) {
        List<Tarea> tasks = tareaRepository.findByTituloContainingIgnoreCase(q);
        List<TareaResponseDTO> result = new ArrayList<>();
        for (Tarea task : tasks) {
            result.add(new TareaResponseDTO(
                task.getId(), task.getTitulo(), task.getDescripcion(),
                task.getEstado(), task.getPrioridad(),
                task.getFechaCreacion(), task.getFechaActualizacion()
            ));
        }
        return result;
    }

    public Map<String, Object> getStatistics() {
    List<Object[]> results = tareaRepository.countByStatus();

    Map<String, Long> countByStatus = new LinkedHashMap<>();
    long total = 0;

    for (Object[] row : results) {
        String status = row[0].toString();
        Long count = (Long) row[1];
        countByStatus.put(status, count);
        total += count;
    }

    Map<String, Object> statistics = new LinkedHashMap<>();
    statistics.put("byStatus", countByStatus);
    statistics.put("total", total);

    return statistics;
}
}