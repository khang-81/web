package com.restaurant.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequest {
    private String name;
    private String phone;
    private String address;
    private Integer guests;
    private LocalDate eventDate;
    private String eventType;
    private Boolean fullService;
}

