package com.comarch.szkolenia.maven;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Główna klasa aplikacji Spring Boot.
 * Uruchamia aplikację webową.
 */
@SpringBootApplication
public class Application {

    /**
     * Metoda główna, punkt wejścia aplikacji.
     * @param args Argumenty wiersza poleceń.
     */
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

}