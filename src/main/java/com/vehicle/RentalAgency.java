package com.vehicle;

import java.util.ArrayList;
import java.util.List;

public class RentalAgency {
    private List<Vehicle> vehicles = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

    public void addVehicle(Vehicle v){
        vehicles.add(v);
    }
    public void addCustomer(Customer c){
        customers.add(c);
    }
    public Vehicle findAvailableVehicle(String model){
        for (Vehicle vehicle: vehicles){
            if (vehicle.isAvailable()){
                return vehicle;
            }
        }
    }
    public Rental rentVehicle(String vehicleId, String customerId, int days){}
    public void returnVehicle(String rentalId){}
    public void generateReport()
}
