package org.example.universomagico.service;

import org.example.universomagico.DTO.HistoriaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ChatGptService {

    @Autowired
    private WebClient webClient;

    private String apikey= System.getenv("API_KEY");

    public Mono<String> gerarHistoria(List<HistoriaDTO> historinhas){

        String personagens = historinhas.stream()
                .map(personagem -> String.format("%s (%s) - Titulo, Heroi: %d, Vilão: %s",
                        personagem.getTitulo(),personagem.getNomeHeroi()
                        ,personagem.getNomeVilao(),personagem.getTema()))
                    .collect(Collectors.joining("\n"));

        String prompt = "Baseado no meu banco de dados faça uma historia com os seguintes dados:\n"+ personagens;
        Map<String, Object> requestBody = Map.of(
                "model","gpt-4o", "messages", List.of(
                   Map.of("role","system","content","Agora você é um criador de historias"),
                        Map.of("role","system","content",prompt)
                )
        );

        return webClient.post()
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .header(HttpHeaders.AUTHORIZATION, "Bearer" + apikey)
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(Map.class)
                .map(response ->{
                    var escolha = (List<Map<String,Object>>) response.get("escolha");
                    if (escolha != null && !escolha.isEmpty()) {
                        Map<String,Object> menssage = (Map<String, Object>) escolha.get(0).get("mensagem");
                        return menssage.get("content").toString();
                    }
                    return "Nenhuma historia foi gerada";
                });
    }
}
