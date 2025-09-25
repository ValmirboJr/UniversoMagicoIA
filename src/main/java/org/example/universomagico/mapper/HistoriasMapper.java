package org.example.universomagico.mapper;

import org.example.universomagico.DTO.HistoriaDTO;
import org.example.universomagico.model.Historias;
import org.springframework.stereotype.Component;

@Component
public class HistoriasMapper {

    public Historias map(HistoriaDTO historiaDTO) {
        Historias historias = new Historias();
        historias.setId(historiaDTO.getId());
        historias.setNomeHeroi(historiaDTO.getNomeHeroi());
        historias.setNomeVilao(historiaDTO.getNomeVilao());
        historias.setTema(historiaDTO.getTema());
        historias.setTitulo(historiaDTO.getTitulo());
        return historias;
    }
    public HistoriaDTO map(Historias historias) {
        HistoriaDTO historiaDTO = new HistoriaDTO();
        historiaDTO.setId(historias.getId());
        historiaDTO.setNomeHeroi(historias.getNomeHeroi());
        historiaDTO.setTema(historias.getTema());
        historiaDTO.setNomeVilao(historias.getNomeVilao());
        historiaDTO.setTitulo(historias.getTitulo());
        return historiaDTO;
    }
}
