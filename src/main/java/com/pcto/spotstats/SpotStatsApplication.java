package com.pcto.spotstats;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpotStatsApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpotStatsApplication.class, args);
        System.out.println("SpotStats avviato su http://localhost:8080");
    }
}
