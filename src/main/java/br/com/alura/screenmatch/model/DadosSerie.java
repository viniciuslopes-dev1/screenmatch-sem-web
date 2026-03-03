package br.com.alura.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosSerie(@JsonAlias("Tittle") String titulo,
                         @JsonAlias("totalSeason") Integer totalTemporada,
                         @JsonAlias("imdbRating") String avaliacao) {
}
