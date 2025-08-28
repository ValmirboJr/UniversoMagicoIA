package org.example.universomagico.service;

import org.example.universomagico.DTO.HistoriaDTO;
import org.example.universomagico.HistoriasMapper;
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

    public HistoriaDTO editarHistoria(Long id,HistoriaDTO historiaDTO) {
        Optional<Historias> historias = historiasRepository.findById(id);
        if (historias.isPresent()) {
            Historias his = historiasMapper.map(historiaDTO);
            historiaDTO.setId(id);
            Historias historiasEdit = historiasRepository.save(his);
            return historiasMapper.map(historiasEdit);
        }
        return null;
    }
}
