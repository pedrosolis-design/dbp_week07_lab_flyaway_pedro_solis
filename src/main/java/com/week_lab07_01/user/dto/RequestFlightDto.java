package com.week_lab07_01.user.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter

public class RequestFlightDto {
    @NotNull
    @NotEmpty
    private Long id;

    @NotNull
    @NotEmpty
    private String airLineName;

    @NotNull
    @NotEmpty
    @Pattern(regexp = "^[A-Z]{2,3}[0-9]{3}$")
    private String flightNumber;

    @NotNull
    @NotEmpty
    private Date estArrivalTime;

    @NotNull
    @NotEmpty
    @Min(1)
    private Integer availableSeats;

}
