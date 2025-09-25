package org.example.universomagico.controller;

import org.example.universomagico.DTO.HistoriaDTO;
import org.example.universomagico.service.HistoriasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/historia")
public class HistoriasController {

    @Autowired
    private HistoriasService historiasService;


    @PostMapping("/criar")
    public ResponseEntity<String> CriarHistoria(@RequestBody HistoriaDTO historiaDTO) {
        HistoriaDTO Criar = historiasService.salvarHistoria(historiaDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Historia Criada com sucesso!");
    }

    @GetMapping("/listar")
    public ResponseEntity<List<HistoriaDTO>> ListarHistorias() {
        List<HistoriaDTO> lista = historiasService.listarHistorias();
        return ResponseEntity.status(HttpStatus.OK)
                .body(lista);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HistoriaDTO> alterarHistoria(@RequestBody HistoriaDTO historiaDTO, @PathVariable long id) {
        return historiasService.buscarHistoriaPorID(id)
                .map(historiaExistente -> {
                    historiaDTO.setId(historiaExistente.getId());
                    HistoriaDTO atualizada = historiasService.editarHistoria(id, historiaDTO);
                    return ResponseEntity.ok(atualizada);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/excluir")
    public ResponseEntity<Void> excluir(@PathVariable long id){
        historiasService.DeletarHistoriaID(id);
        return ResponseEntity.noContent().build();
    }
}
