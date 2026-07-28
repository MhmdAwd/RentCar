public class Car {
    private final int id, year;
    private final String model , brand;
    private double ratePerDay;
    private final double taxRate = 0.14;
    private boolean available;
    private static int carCount = 0;

    Car (int id, String brand, String model, int year) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    Car (int id, String brand, String model, int year, double ratePerDay) {
        this(id, brand, model, year);
        this.ratePerDay = ratePerDay;
    }

    public int getId() {
        return id;
    }

    public int getYear() {
        return year;
    }

    public String getModel() {
        return model;
    }

    public String getBrand() {
        return brand;
    }

    public double getRatePerDay() {
        return ratePerDay;
    }

    public void setRatePerDay(double ratePerDay) {
        this.ratePerDay = ratePerDay;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public static int getCarCount() {
        return carCount;
    }

    public static void setCarCount(int carCount) {
        Car.carCount += carCount;
    }



    public void printCars() {
        System.out.println( " Car ID: " + id + " - Car model: " + model + " - Car Brand: " + brand + " - Car year: " + year + " - Car daily rate: " + ratePerDay );
    }

    public void setRatePerDay(Double ratePerDay){
        this.ratePerDay = ratePerDay;
    }
}
