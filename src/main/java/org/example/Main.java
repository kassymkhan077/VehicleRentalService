package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        RentalSystem rental = new RentalSystem();

        rental.addVehicle(new Car("V001", "Toyota", "Camry", 50.0, 5));
        rental.addVehicle(new Car("V002", "BMW", "X5", 120.0, 5));
        rental.addVehicle(new Car("V003", "Kia", "Rio", 30.0, 4));
        rental.addVehicle(new Car("V004", "Tesla", "Model S", 150.0, 5));

        Client client = new Client("John Doe", "DL12345678");

        System.out.println("=== All Vehicles (Unsorted) ===");
        printList(rental.getAllVehicles());

        System.out.println("\n=== Sorted by Price (Low to High) ===");
        rental.sortByPriceAscending();
        printList(rental.getAllVehicles());

        System.out.println("\n=== Filter: Cheaper than $60 ===");
        List<Vehicle> cheapCars = rental.filterByMaxPrice(60.0);
        printList(cheapCars);

        System.out.println("\n=== Search: 'Tesla' ===");
        List<Vehicle> searchResult = rental.searchByBrand("Tesla");
        printList(searchResult);

        System.out.println("\n=== Client Info ===");
        System.out.println(client);


        VehicleRepository repo = new VehicleRepository();

        Car myCar = new Car("C100", "Porsche", "911", 500.0, 2);

        repo.save(myCar);
        System.out.println("Car saved to DB!");

        System.out.println("Vehicles in DB:");
        repo.findAll().forEach(System.out::println);

        repo.updatePrice("C100", 600.0);
        System.out.println("Price updated!");

        repo.delete("C100");
    }

    private static void printList(List<Vehicle> list) {
        for (Vehicle v : list) {
            System.out.println(v);
        }
    }
}