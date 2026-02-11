package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class RentalSystem {
    private List<Vehicle> inventory;

    public RentalSystem() {
        this.inventory = new ArrayList<>();
    }

    public void addVehicle(Vehicle vehicle) {
        inventory.add(vehicle);
    }

    public List<Vehicle> getAllVehicles() {
        return inventory;
    }

    public List<Vehicle> filterByMaxPrice(double maxPrice) {
        return inventory.stream()
                .filter(v -> v.getPricePerDay() <= maxPrice)
                .collect(Collectors.toList());
    }

    public List<Vehicle> searchByBrand(String brandPart) {
        return inventory.stream()
                .filter(v -> v.getBrand().toLowerCase().contains(brandPart.toLowerCase()))
                .collect(Collectors.toList());
    }

    public void sortByPriceAscending() {
        Collections.sort(inventory);
    }
}