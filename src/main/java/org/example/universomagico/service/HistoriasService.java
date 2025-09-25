package org.example.universomagico.service;

import jakarta.persistence.EntityNotFoundException;
import org.example.universomagico.DTO.HistoriaDTO;
import org.example.universomagico.mapper.HistoriasMapper;
import org.example.universomagico.model.Historias;
import org.example.universomagico.repository.HistoriasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class HistoriasService {

    @Autowired
    private HistoriasRepository historiasRepository;

    @Autowired
    private HistoriasMapper historiasMapper;

    public HistoriaDTO salvarHistoria(HistoriaDTO historiaDTO) {
        Historias historias = historiasMapper.map(historiaDTO);
       historiasRepository.save(historias);
       return historiasMapper.map(historias);
    }
    public List<HistoriaDTO> listarHistorias() {
      List<Historias> historias = historiasRepository.findAll();
      return  historias.stream()
              .map(historiasMapper::map)
              .collect(Collectors.toList());
    }
    public void DeletarHistoriaID(long id) {
        historiasRepository.deleteById(id);
    }

    public Optional<Historias> buscarHistoriaPorID(long id) {
        return historiasRepository.findById(id);
    }


    public HistoriaDTO editarHistoria(Long id,HistoriaDTO historiaDTO) {
        if (!historiasRepository.existsById(id)) {
            throw new EntityNotFoundException("História não encontrada com ID: " + id);
        }
        historiaDTO.setId(id);
        Historias historia = historiasMapper.map(historiaDTO);
        Historias historiaSalva = historiasRepository.save(historia);
        return historiasMapper.map(historiaSalva);
    }
}
