package org.example.universomagico.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Historias")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Historias{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomeHeroi;
    private String tema;
    private String nomeVilao;
}
