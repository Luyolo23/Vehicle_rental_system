package com.vehicle;

import java.time.LocalDate;

public record Rental(String rentalId, Vehicle vehicle, Customer customer, LocalDate startDate, LocalDate endDate, double totalCost) {
}
