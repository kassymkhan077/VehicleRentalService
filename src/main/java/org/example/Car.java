package org.example;

public class Car extends Vehicle {
    private int seats;

    public Car(String id, String brand, String model, double pricePerDay, int seats) {
        super(id, brand, model, pricePerDay);
        this.seats = seats;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    @Override
    public String getVehicleType() {
        return "Car";
    }

    @Override
    public String toString() {
        return super.toString() + ", Seats: " + seats;
    }
}