package com.nertom.tiendamoviles;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class TiendaMovilesApplication {

    public static void main(final String[] args) {
        SpringApplication.run(TiendaMovilesApplication.class, args);
    }
}
