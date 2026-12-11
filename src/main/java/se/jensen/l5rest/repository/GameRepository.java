package se.jensen.l5rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.jensen.l5rest.model.Game;

public interface GameRepository extends JpaRepository<Game, Long> {
}
