package com.example.puntopc1.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import org.antlr.v4.runtime.misc.NotNull;

import java.util.Date;

public class RequestFlightDto {

    @NotNull
    @NotEmpty
    private String airLine;

    @NotNull
    @NotEmpty
    @Pattern(regexp = "^[A-Z]{2,3}[0-9]{3}$")
    private String flightName;

    @NotNull
    @NotEmpty
    private Date estDepartureTime;

    @NotNull
    @NotEmpty
    private Date estArrivalTime;

    @NotNull
    @NotEmpty
    @Min(0)
    private Integer availableSeats;
}
