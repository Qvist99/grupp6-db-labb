package se.iths.qvist99.grupp6labb.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.qvist99.grupp6labb.model.Car;

public interface CarRepository extends MongoRepository<Car, String> {
}
