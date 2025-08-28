package org.example.universomagico.controller;

import org.example.universomagico.DTO.HistoriaDTO;
import org.example.universomagico.model.Historias;
import org.example.universomagico.service.HistoriasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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





}
