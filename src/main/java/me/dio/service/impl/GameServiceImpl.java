package me.dio.service.impl;

import me.dio.domain.model.Game;
import me.dio.domain.repository.GameRepository;
import me.dio.service.GameService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameServiceImpl implements GameService {

    private final GameRepository gameRepository;

    public GameServiceImpl(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @Override
    public List<Game> findAll() {
        return gameRepository.findAll();
    }

    @Override
    public Game findById(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Game não encontrado"));
    }

    @Override
    public Game create(Game gameToCreate) {
        return gameRepository.save(gameToCreate);
    }
}
