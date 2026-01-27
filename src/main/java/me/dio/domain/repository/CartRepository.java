package me.dio.domain.repository;

import me.dio.domain.model.Cart;
import me.dio.domain.model.User;
import me.dio.domain.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

    boolean existsByUser(User user);

    boolean existsByUserAndGamesContaining(User user, Game game);

    @Query("SELECT c FROM Cart c JOIN FETCH c.games WHERE c.id = :id")
    Optional<Cart> findByIdWithGames(@Param("id") Long id);
}
