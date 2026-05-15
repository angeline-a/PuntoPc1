package com.example.puntopc1.controller;

import com.example.puntopc1.model.Flight;
import com.example.puntopc1.repository.FlightRepository;
import com.example.puntopc1.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {

    @Autowired
    private FlightService flightService;

    @Autowired
    private FlightRepository flightRepository;

    @PostMapping("/create")
    public Flight createFlight(@RequestBody Flight flight) {
        return flightRepository.save(flight);
    }

    @GetMapping("/search")
    public List<Flight> searchFlights(@RequestParam String origin, @RequestParam String destination) {
        return flightRepository.findByOriginAndDestination(origin, destination);
    }

    @PostMapping("/book")
    public String bookFlight(@RequestParam Long id) {
        flightService.bookFlight(id);
        return "Reserva completada";
    }

    @DeleteMapping("/cleanup")
    public ResponseEntity<Void> cleanup() {
        flightService.deleteAll();
        return ResponseEntity.noContent().build();
    }
}