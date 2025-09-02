package com.bacongamehouse.lojaGames.games;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Game")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Game {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;
    @Enumerated(EnumType.STRING)
    private Estilo estilo;
    private double preco;
    private String tamanho;
    private boolean disponivel;
    @Enumerated(EnumType.STRING)
    private Console console;

}
