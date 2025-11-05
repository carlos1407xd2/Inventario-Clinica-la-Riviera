package com.org.inventory.persistence.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="serviciosede")
@Data                   // Genera getters, setters, equals, hashCode y toString
@NoArgsConstructor       // Constructor sin argumentos
@AllArgsConstructor      // Constructor con todos los argumentos
@Builder
public class ServicioSede {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdServicioSede")
    private Integer idServicioSede;

    @Column(name = "nomServicioSede", length = 100)
    private String nomServicioSede;
}
