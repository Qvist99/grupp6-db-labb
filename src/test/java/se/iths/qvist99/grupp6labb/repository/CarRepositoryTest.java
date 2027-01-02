package se.iths.qvist99.grupp6labb.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.qvist99.grupp6labb.model.Car;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
public class CarRepositoryTest {
    @Autowired
    private CarRepository carRepository;


    @BeforeEach
    void setUp() {
        carRepository.deleteAll();
    }


    @Test
    void shouldSaveAndFindCar() {
        Car car = new Car("Test car", "bmw");

        carRepository.save(car);

        Optional<Car> result = carRepository.findById(car.getId());

        assertTrue(result.isPresent());

        Car found = result.get();

        assertEquals("Test car", found.getName());

    }

    @Test
    void shouldThrowErrorForMissingRequiredFieldValue() {
        Car missingName = new Car(null, "Volvo");
        Car missingManufacturer = new Car("test car", null);

        assertAll(
                () -> assertThrows(
                        DataIntegrityViolationException.class,
                        () -> carRepository.save(missingName)),
                () -> assertThrows(
                        DataIntegrityViolationException.class,
                        () -> carRepository.save(missingManufacturer))
        );

    }


}
