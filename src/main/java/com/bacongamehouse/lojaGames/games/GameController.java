package com.bacongamehouse.lojaGames.games;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/games")
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;

    @PostMapping
    public void cadastrar(@RequestBody @Valid GameDTO dto){

        gameService.criarGame(dto);
    }

    @GetMapping
    public List<GameDTO> buscarTodos(){
        return gameService.buscarTodos();
    }

    @GetMapping("/{id}")
    public GameDTO buscarPorId(@PathVariable @NotNull Long id){
        return gameService.buscaPorId(id);
    }
    @PutMapping("/{id}")
    public  GameDTO atulizar(@PathVariable @NotNull Long id, @RequestBody @Valid GameDTO dto){
        GameDTO gameAtualiada = gameService.atualizarGame(id,dto);
        return gameAtualiada;
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable @NotNull Long id){
        gameService.excluir(id);
    }
}
