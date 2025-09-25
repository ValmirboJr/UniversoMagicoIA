package org.example.universomagico.controller;

import org.example.universomagico.DTO.HistoriaDTO;
import org.example.universomagico.model.Historias;
import org.example.universomagico.service.ChatGptService;
import org.example.universomagico.service.HistoriasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
public class CriadorController {

    @Autowired
    private ChatGptService chatGptService;

    @Autowired
    private HistoriasService historiasService;

    @GetMapping("/gerar")
    public Mono<ResponseEntity<String>>gerarHistoria () {
        List<HistoriaDTO> historinhas = historiasService.listarHistorias();
        return chatGptService.gerarHistoria(historinhas)
        .map(historia -> ResponseEntity.ok(historia))
                .defaultIfEmpty(ResponseEntity.noContent().build());

    }
}
