package se.iths.qvist99.grupp6labb.repository;

import se.iths.qvist99.grupp6labb.model.Game;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GameRepository
        extends MongoRepository<Game, String> {
}
