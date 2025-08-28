package org.example.universomagico.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HistoriaDTO {

    private Long id;
    private String nomeHeroi;
    private String tema;
    private String nomeVilao;
}
