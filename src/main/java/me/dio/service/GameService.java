package me.dio.service;

import me.dio.domain.model.Game;
import java.util.List;

public interface GameService {

    List<Game> findAll();

    Game findById(Long id);

    Game create(Game gameToCreate);
}
