    package org.example.universomagico.model;

    import jakarta.persistence.*;
    import lombok.AllArgsConstructor;
    import lombok.Data;
    import lombok.NoArgsConstructor;
    import org.example.universomagico.enums.Tema;

    @Entity
    @Table(name = "historias")
    @NoArgsConstructor
    @AllArgsConstructor
    @Data
    public class Historias{

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String nomeHeroi;
        @Enumerated(EnumType.STRING)
        private Tema tema;
        private String nomeVilao;
        private String titulo;
    }
