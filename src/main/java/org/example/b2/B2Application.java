package org.example.b2;

import org.example.b2.service.DemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class B2Application implements CommandLineRunner {

    @Autowired
    private DemoService demoService;

    public static void main(String[] args) {
        SpringApplication.run(B2Application.class, args);
    }

    @Override
    public void run(String... args) {

        demoService.applyDiscount("U001", "VIP");

        demoService.applyDiscount("U002", "EXPIRED");

        demoService.applyDiscount("U003", "ABC123");
    }
}