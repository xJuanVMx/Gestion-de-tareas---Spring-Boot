package com.JuanD.GestionTareas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.JuanD.GestionTareas.enums.EstadoTarea;
import com.JuanD.GestionTareas.enums.PrioridadTarea;
import com.JuanD.GestionTareas.model.Tarea;
import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {

    List<Tarea> findByEstado(EstadoTarea estado);

    List<Tarea> findByPrioridad(PrioridadTarea prioridad);

    List<Tarea> findByTituloContainingIgnoreCase(String titulo);

    @Query("SELECT t.estado, COUNT(t) FROM Tarea t GROUP BY t.estado")
    List<Object[]> countByStatus();

}
