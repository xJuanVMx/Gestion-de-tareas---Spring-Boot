package com.JuanD.GestionTareas.dto;

import java.time.LocalDateTime;

import com.JuanD.GestionTareas.enums.EstadoTarea;
import com.JuanD.GestionTareas.enums.PrioridadTarea;  

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TareaResponseDTO {

    private Long id;
    private String titulo;
    private String descripcion;
    private EstadoTarea estado;
    private PrioridadTarea prioridad;        
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion; 

}