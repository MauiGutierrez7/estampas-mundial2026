package com.album.mundial;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private EstampaRepository repository;

    @Override
    public void run(String... args) throws Exception {
        // Solo inicializamos si la base de datos está vacía
        if (repository.count() == 0) {
            List<Estampa> estampasIniciales = new ArrayList<>();

            // 1. Cargar sección especial FWC (19 estampas)
            for (int i = 1; i <= 19; i++) {
                estampasIniciales.add(new Estampa("FWC", i, false));
            }

            // 2. Cargar los equipos regulares (20 estampas cada uno)
            // Dentro de DataInitializer.java, busca la lista de equipos y actualízala así:
            List<String> equipos = Arrays.asList(
                    "Mexico", "Sudafrica", "Korea", "Chequia", "Canada",
                    "Bosnia", "Catar", "Suiza", "Brasil", "Marruecos",
                    "Haiti", "Escocia", "EUA", "Paraguay", "Australia",
                    "Turquia", "Alemania", "Curazao", "Costa M", "Ecuador",
                    "Paises Bajo", "Japon", "Suecia", "Tunez", "Belgica",
                    "Egipto", "Iran", "Nueva Zela", "Españitaa", "Cabo Verde",
                    "Arabia Saud", "Uruguay", "Francia", "Senegal", "Irak",
                    "Noruega", "Argentina", "Argelia", "Austria", "Jordania",
                    "Portugal", "Congo", "Uzbekistan", "Colombia",
                    "Inglaterra", "Croacia", "Ghana", "Panama"
            );

            for (String equipo : equipos) {
                for (int i = 1; i <= 20; i++) {
                    estampasIniciales.add(new Estampa(equipo, i, false));
                }
            }

            // 3. Cargar sección especial Coca Cola (14 estampas)
            for (int i = 1; i <= 14; i++) {
                estampasIniciales.add(new Estampa("Coca Cola", i, false));
            }

            // Guardamos todo en la base de datos de un solo golpe
            repository.saveAll(estampasIniciales);
            System.out.println("¡Base de datos inicializada con la estructura oficial del álbum!");
        }
    }
}
