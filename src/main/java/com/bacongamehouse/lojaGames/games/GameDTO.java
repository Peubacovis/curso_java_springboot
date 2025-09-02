package com.bacongamehouse.lojaGames.games;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GameDTO {
    private Long id;
    @NotBlank
    private String nome;
    private Estilo estilo;
    @Positive
    private double preco;
    private String tamanho;
    private boolean disponivel;
    private Console console;
}
