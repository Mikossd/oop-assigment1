public class Main {
    public static void main(String[] args) {
        RentalAgency agency = new RentalAgency(4);

        RentalCar car1 = new RentalCar("Toyota Camry", 2023, 55.0);
        RentalCar car2 = new RentalCar("Hyundai Elantra", 2022, 40.0);
        RentalCar car3 = new RentalCar("Kia K5", 50.0); // год по умолчанию 2024
        RentalCar car4 = new RentalCar("Toyota Corolla", 2021, 35.0);

        agency.add(car1);
        agency.add(car2);
        agency.add(car3);
        agency.add(car4);

        System.out.println("=== All cars ===");
        agency.printAll();

        RentalCar extra = new RentalCar("BMW X5", 2025, 120.0);
        System.out.println("\nAdd extra car when full: " + agency.add(extra));

        System.out.println("\n=== Behaviour methods ===");
        System.out.println("Rent car1: " + car1.rent());
        System.out.println("Rent car1 again: " + car1.rent());
        System.out.println("Cost of car2 for 3 days: " + car2.calculateRentalCost(3));
        car3.applyDiscount(10);
        System.out.println("car3 after 10% discount: " + car3);
        System.out.println("Return car1: " + car1.returnCar());

        System.out.println("\n=== Statistics & filter ===");
        System.out.printf("Average daily rate: %.2f%n", agency.averageDailyRate());
        car2.rent();
        System.out.println("Available cars:");
        for (RentalCar car : agency.getAvailableCars()) {
            System.out.println("  " + car);
        }

        System.out.println("\n=== Search ===");
        System.out.println("Find by ID " + car2.getId() + ": " + agency.findById(car2.getId()));
        System.out.println("Find by model 'Toyota':");
        for (RentalCar car : agency.findByModel("Toyota")) {
            System.out.println("  " + car);
        }

        System.out.println("\n=== Remove by ID ===");
        System.out.println("Remove ID " + car4.getId() + ": " + agency.removeById(car4.getId()));
        agency.printAll();
        
        System.out.println("\n=== Validation ===");
        try {
            new RentalCar("Lada", 2020, -20.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected invalid rate: " + e.getMessage());
        }
        try {
            car1.setModel("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected empty model: " + e.getMessage());
        }
    }
}