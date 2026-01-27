package me.dio.controller;

import me.dio.domain.model.Game;
import me.dio.service.GameService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/games")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    // Listar todos os jogos
    @GetMapping
    public ResponseEntity<List<Game>> findAll() {
        return ResponseEntity.ok(gameService.findAll());
    }

    // Buscar jogo por ID
    @GetMapping("/{id}")
    public ResponseEntity<Game> findById(@PathVariable Long id) {
        return ResponseEntity.ok(gameService.findById(id));
    }

    // Criar novo jogo
    @PostMapping
    public ResponseEntity<Game> create(@RequestBody Game game) {
        Game createdGame = gameService.create(game);
        return ResponseEntity.created(URI.create("/games/" + createdGame.getId()))
                .body(createdGame);
    }
}
