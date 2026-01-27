package me.dio.domain.repository;

import me.dio.domain.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import me.dio.domain.model.User;
import me.dio.domain.model.Game;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;



@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("SELECT CASE WHEN COUNT(o) > 0 THEN true ELSE false END " +
            "FROM Order o JOIN o.games g " +
            "WHERE o.user = :user AND g = :game")
    boolean existsByUserAndGame(@Param("user") User user, @Param("game") Game game);

    // Busca todos os pedidos já carregando os jogos
    @Query("SELECT DISTINCT o FROM Order o JOIN FETCH o.games")
    List<Order> findAllWithGames();

    // Busca um pedido por ID já carregando os jogos
    @Query("SELECT o FROM Order o JOIN FETCH o.games WHERE o.id = :id")
    Optional<Order> findByIdWithGames(@Param("id") Long id);
}


