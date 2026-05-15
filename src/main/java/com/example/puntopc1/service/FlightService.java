package com.example.puntopc1.service;

import com.example.puntopc1.model.Flight;
import com.example.puntopc1.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FlightService {

    @Autowired
    private FlightRepository flightRepository;

    @Transactional
    public void bookFlight(Long flightId) {
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Vuelo no encontrado"));

        if (flight.getAvailableSeats() > 0) {
            flight.setAvailableSeats(flight.getAvailableSeats() - 1);
            flightRepository.save(flight);
        } else {
            throw new RuntimeException("No hay asientos disponibles");
        }
    }

    public void deleteAll() {
        flightRepository.deleteAll();
    }
}