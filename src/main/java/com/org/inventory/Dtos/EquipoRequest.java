package com.org.inventory.Dtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EquipoRequest {
    private Integer idTipoEquipo;
    private Integer idServicioSede;
    private Integer idLocalizacion;
    private String serie;
    private String inventario;
    private LocalDate fecInstalacion;
}