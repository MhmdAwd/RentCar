public class Customer {
    private int id, phoneNumber;
    private int rentedCarId = -1;
    private int numberOfRentedDays = 0;
    private double totalPaid = 0.0;
    private static int customersCount;
    private String name;
    void printCustomers() {
        System.out.println( " _ " + id + " _ " + name + " _ " );
    }
    Customer(int id, String name, int phoneNumber){
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public int getRentedCarId() {
        return rentedCarId;
    }

    public void setRentedCarId(int rentedCarId) {
        this.rentedCarId = rentedCarId;
    }

    public int getNumberOfRentedDays() {
        return numberOfRentedDays;
    }

    public void setNumberOfRentedDays(int numberOfRentedDays) {
        this.numberOfRentedDays = numberOfRentedDays;
    }

    public double getTotalPaid() {
        return totalPaid;
    }

    public void setTotalPaid(double totalPaid) {
        this.totalPaid = totalPaid;
    }

    public static int getCustomersCount() {
        return customersCount;
    }

    public static void setCustomersCount(int customersCount) {
        Customer.customersCount += customersCount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
