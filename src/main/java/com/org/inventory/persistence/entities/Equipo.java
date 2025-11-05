package com.org.inventory.persistence.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name="equipos")
@Data                   // Genera getters, setters, equals, hashCode y toString
@NoArgsConstructor       // Constructor sin argumentos
@AllArgsConstructor      // Constructor con todos los argumentos
@Builder
public class Equipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdEquipo")
    private Integer idEquipo;

    @ManyToOne
    @JoinColumn(name = "IdTipoEquipo")
    private TipoEquipo tipoEquipo;

    @ManyToOne
    @JoinColumn(name = "IdServicioSede")
    private ServicioSede servicioSede;

    @ManyToOne
    @JoinColumn(name = "IdLocalizacion")
    private Localizacion localizacion;

    @Column(name = "serie", length = 100)
    private String serie;

    @Column(name = "inventario", length = 100)
    private String inventario;

    @Column(name = "fecInstalacion")
    private LocalDate fecInstalacion;


}
