package com.bacongamehouse.lojaGames.games;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class GameService {

    private final GameRepository gameRepository;

    private final ModelMapper modelMapper;

    public GameDTO criarGame(GameDTO dto){
        Game game = modelMapper.map(dto, Game.class);
        gameRepository.save(game);

       return modelMapper.map(game, GameDTO.class);
    }

    public List<GameDTO> buscarTodos() {
        return gameRepository.findAll().stream().map(p -> modelMapper.map(p, GameDTO.class)).
                collect(Collectors.toList());
    }

    public GameDTO buscaPorId(Long id) {
        Game game = gameRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
        return modelMapper.map(game, GameDTO.class);
    }

    public GameDTO atualizarGame(Long id, GameDTO dto) {
        Game game = modelMapper.map(dto, Game.class);
        game.setId(id);
        game = gameRepository.save(game);
        return modelMapper.map(game, GameDTO.class);
    }

    public void excluir(Long id) {
        gameRepository.deleteById(id);
    }
}
