public class LuxuryCar extends Car{
    private double insurance = 0.0; //ONCE TO EVERY RENTAL
    private static final int MINIMUM_RENTAL_DAYS = 3;

//    LuxuryCar(int id, String brand, String model, int year, double rate) {
//        super(id, brand, model, year, rate);
//    }


    public LuxuryCar(int id, String brand, String model, int year, double rate, double insurance) {
        super(id, brand, model, year, rate);
        this.insurance = insurance;
    }

    public static int getMINIMUM_RENTAL_DAYS() {
        return MINIMUM_RENTAL_DAYS;
    }

    public double getInsurance() {
        return insurance;
    }

    public void setInsurance(double insurance) {
        this.insurance = insurance;
    }
}
