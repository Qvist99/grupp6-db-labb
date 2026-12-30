package se.iths.qvist99.grupp6labb;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.qvist99.grupp6labb.model.Car;
import se.iths.qvist99.grupp6labb.repository.CarRepository;

@SpringBootApplication
public class Grupp6LabbApplication implements CommandLineRunner {
    @Value("${app.run.enabled:true}")
    private boolean runEnabled;
    private final CarRepository carRepository;

    public Grupp6LabbApplication(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(Grupp6LabbApplication.class, args);
    }


    @Override
    public void run(String... args) {
       if (!runEnabled) {
            return;
        }
      
      
        saveCar();
        listCars();
    }


    private void saveCar() {
        Car car = new Car("Volvo XC60", "Volvo");
        car.setColor("Blue");
        car.setYear(2022);

        carRepository.save(car);
    }

    private void listCars() {
        carRepository.findAll().forEach(car -> IO.println(car.toString()));
    }
}

