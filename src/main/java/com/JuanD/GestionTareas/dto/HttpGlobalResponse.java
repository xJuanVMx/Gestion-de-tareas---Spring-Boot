package com.JuanD.GestionTareas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class HttpGlobalResponse<T> {

    private boolean success;
    private String message;
    private T data;
}