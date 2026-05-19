package com.ffeoe.ffeoe.dominio;

import jakarta.persistence.*;
import lombok.*;
import java.util.Set;

@Entity
@Table(name = "tecnologias")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tecnologia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTecnologia;

    @Column(nullable = false, unique = true)
    private String nombre;

    private String tipo;

    @ManyToMany(mappedBy = "tecnologias")
    private Set<Proyecto> proyectos;
}
