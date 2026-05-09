package com.week_lab07_01.user.dto;
import java.util.List;

public record NewFlightManyRequestDto(List<CreateFlightRequest> inputs) {}