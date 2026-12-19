public class RentalAgency {
    private final RentalCar[] cars;
    private int count;

    public RentalAgency(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.cars = new RentalCar[capacity];
        this.count = 0;
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return cars.length;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == cars.length;
    }

    public boolean add(RentalCar car) {
        if (car == null) {
            throw new IllegalArgumentException("Car cannot be null");
        }
        if (isFull()) {
            return false;
        }
        cars[count++] = car;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (cars[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    cars[j] = cars[j + 1];
                }
                cars[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public RentalCar findById(int id) {
        for (int i = 0; i < count; i++) {
            if (cars[i].getId() == id) {
                return cars[i];
            }
        }
        return null;
    }

    public RentalCar[] findByModel(String query) {
        if (query == null || query.trim().isEmpty()) {
            return new RentalCar[0];
        }
        String lower = query.trim().toLowerCase();
        int matches = 0;
        for (int i = 0; i < count; i++) {
            if (cars[i].getModel().toLowerCase().contains(lower)) {
                matches++;
            }
        }
        RentalCar[] result = new RentalCar[matches];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (cars[i].getModel().toLowerCase().contains(lower)) {
                result[idx++] = cars[i];
            }
        }
        return result;
    }

    public double averageDailyRate() {
        if (isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += cars[i].getDailyRate();
        }
        return sum / count;
    }

    public RentalCar[] getAvailableCars() {
        int availableCount = 0;
        for (int i = 0; i < count; i++) {
            if (cars[i].isAvailable()) {
                availableCount++;
            }
        }
        RentalCar[] result = new RentalCar[availableCount];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (cars[i].isAvailable()) {
                result[idx++] = cars[i];
            }
        }
        return result;
    }

    public void printAll() {
        if (isEmpty()) {
            System.out.println("Agency has no cars.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(cars[i]);
        }
    }
}