package me.dio.domain.repository;

import me.dio.domain.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {

    boolean existsByTitle(String title);

    Optional<Game> findByTitle(String title);

    List<Game> findByGenre(String genre);
}
