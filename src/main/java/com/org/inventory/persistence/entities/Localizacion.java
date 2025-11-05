package com.org.inventory.persistence.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="localizacion")
@Data                   // Genera getters, setters, equals, hashCode y toString
@NoArgsConstructor       // Constructor sin argumentos
@AllArgsConstructor      // Constructor con todos los argumentos
@Builder
public class Localizacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdLocalizacion")
    private Integer idLocalizacion;

    @Column(name = "nomLocalizacion", length = 100)
    private String nomLocalizacion;

    @ManyToOne
    @JoinColumn(name = "IdServicioSede")
    private ServicioSede servicioSede;
}
