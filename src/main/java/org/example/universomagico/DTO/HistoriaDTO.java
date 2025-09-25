package org.example.universomagico.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.universomagico.enums.Tema;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HistoriaDTO {

    private Long id;
    private String nomeHeroi;
    private Tema tema;
    private String nomeVilao;
    private String titulo;
}
