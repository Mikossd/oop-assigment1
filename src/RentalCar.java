public class RentalCar {
    private static int nextId = 1;

    private final int id;
    private String model;
    private int year;
    private double dailyRate;
    private boolean availabe;

    public RentalCar(String model, int year, double dailyRate){
        this.id = nextId++;
        this.model = model;
        this.dailyRate = dailyRate;
        this.availabe = true;
    }

    public RentalCar(String model, double dailyRate){
        this(model,2024, dailyRate);

    }

    public int getId(){
        return id;
    }
    public String getModel(){
        return Model;
    }
    public int getYear(){
        return year;
    }
    public double getDailyRate(){
        return dailyRate;
    }
    public boolean isAvailabe(){
        return available;
    }

}
