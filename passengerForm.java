package com.flight.form;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PassengerForm {

    @NotBlank(message = "Passenger name is required")
    private String passengerName;

    @NotNull(message = "Age is required")
    @Min(value = 1, message = "Age must be at least 1")
    @Max(value = 120, message = "Please enter a valid age")
    private Integer age;

    @NotBlank(message = "Please select a gender")
    private String gender;

}