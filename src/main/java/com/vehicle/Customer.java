package com.vehicle;

import java.util.List;

public record Customer(String customerId, String name, String email, String phone, List<Rental> rentalHistory) {

    public void addRental(Rental rental){
        rentalHistory.add(rental);
    }
}
