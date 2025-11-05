package com.org.inventory.persistence.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="tipoequipo")
@Data                   // Genera getters, setters, equals, hashCode y toString
@NoArgsConstructor       // Constructor sin argumentos
@AllArgsConstructor      // Constructor con todos los argumentos
@Builder
public class TipoEquipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdTipoEquipo")
    private Integer idTipoEquipo;

    @Column(name = "marca", length = 100)
    private String marca;

    @Column(name = "modelo", length = 100)
    private String modelo;

    @Column(name = "tipoequipo", length = 100)
    private String tipoEquipo;
}

