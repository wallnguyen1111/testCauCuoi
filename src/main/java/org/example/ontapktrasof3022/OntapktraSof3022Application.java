package org.example.ontapktrasof3022;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@ComponentScan(basePackages = {
        "org.example.ontapktrasof3022.buoi1",
        "org.example.ontapktrasof3022.buoi2"
})
public class OntapktraSof3022Application {

    public static void main(String[] args) {
        SpringApplication.run(OntapktraSof3022Application.class, args);
    }

}
