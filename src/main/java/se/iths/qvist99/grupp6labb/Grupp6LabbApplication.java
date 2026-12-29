package se.iths.qvist99.grupp6labb;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Grupp6LabbApplication implements CommandLineRunner {

    @Value("${app.run.enabled:true}")
    private boolean runEnabled;

    public static void main(String[] args) {
        SpringApplication.run(Grupp6LabbApplication.class, args);
    }

    @Override
    public void run(String... args) {

        if (!runEnabled) {
            return;
        }
    }

}