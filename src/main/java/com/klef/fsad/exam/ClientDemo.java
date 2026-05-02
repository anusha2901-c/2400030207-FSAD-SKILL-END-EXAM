package com.klef.fsad.exam;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class ClientDemo implements CommandLineRunner {

    private final TransportRepository repo;

    public ClientDemo(TransportRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {

        // Insert records using persistent object
        repo.save(new Transport("Bus", LocalDate.now(), "Active"));
        repo.save(new Transport("Train", LocalDate.now(), "Pending"));
        repo.save(new Transport("Flight", LocalDate.now(), "Completed"));

        System.out.println("Records Inserted!");

        // View all records using HQL (no WHERE)
        List<Transport> list = repo.getAllTransports();

        System.out.println("---- Transport Records ----");

        for (Transport t : list) {
            System.out.println(
                t.getId() + " | " +
                t.getName() + " | " +
                t.getDate() + " | " +
                t.getStatus()
            );
        }
    }
}