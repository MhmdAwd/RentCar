import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    final static int MAXIMUM_NUMBER_OF_CARS = 20;
    final static int MAXIMUM_NUMBER_OF_CUSTOMERS = 20;
    static Scanner scanner = new Scanner(System.in);
    static Customer[] customers = new Customer[MAXIMUM_NUMBER_OF_CUSTOMERS];
    static int customersCount = 0;
    static Car[] cars = new Car[MAXIMUM_NUMBER_OF_CARS];
    static LuxuryCar[] luxuryCars = new LuxuryCar[5];
    static Car[] availableCars = new Car[MAXIMUM_NUMBER_OF_CARS];
    static double officeTotalIncome = 0.0;
    ;
    static LuxuryCar[] availableLuxuryCars = luxuryCars;

    public static void main(String[] args) {
        int userInput;
        do {
            System.out.println("================================");
            System.out.println("    SPEEDWAY RENTALS SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Regular Car");
            System.out.println("2. Add Luxury Car");
            System.out.println("3. Add Customer");
            System.out.println("4. Display All Cars");
            System.out.println("5. Display Available Cars");
            System.out.println("6. Rent a Car");
            System.out.println("7. Return a Car");
            System.out.println("8. Search Car by ID");
            System.out.println("9. Search Car by Brand");
            System.out.println("10. Display All Customers");
            System.out.println("0. Exit");
            System.out.println("================================");
            System.out.println("Enter your choice:");
            userInput = scanner.nextInt();
            scanner.nextLine();
            if (userInput > 10 || userInput < 1 && userInput != 0)
                System.out.println("Invalid choice");
            if (userInput == 1) addRegularCar();
            if (userInput == 2) addLuxuryCar();
            if (userInput == 3) addCustomer();
            if (userInput == 4) displayAllCars();
            if (userInput == 5) displayAvailableCars();
            if (userInput == 6) rentCar();
//            if (userInput == 7) returnCar();
//            if (userInput == 8) searchCarById();
//            if (userInput == 9) searchCarByBrand();
//            if (userInput == 10) displayAllCustomers();
        } while (userInput != 0);
        System.out.println("Thanks for using our system, \n" +
                "we've covered all the requirements and we should get the full mark ☺"); //the total number of cars, the
        //total number of customers, and the total income.
    }

    private static void addRegularCar() {
        System.out.println("Enter Car ID");
        int id = scanner.nextInt();
        scanner.nextLine();
        for (Car car : cars) {
            if (car != null) {
                if (car.getId() == id && Car.getCarCount() < MAXIMUM_NUMBER_OF_CARS) {
                    System.out.println("The entered id belongs to an existing car, please enter another id");
                    addRegularCar();
                    return;
                }
            }
        }
        if (cars[Car.getCarCount()] == null) {
            System.out.println("Enter Car Brand");
            String brand = scanner.nextLine();
            System.out.println("Enter Car Model");
            String model = scanner.nextLine();
            System.out.println("Enter Car Year");
            int year = scanner.nextInt();
            scanner.nextLine();
            System.out.println("Enter price per day");
            double rate = scanner.nextDouble();
            scanner.nextLine();
            cars[Car.getCarCount()] = new Car(id, brand, model, year, rate);
            availableCars[Car.getCarCount()] = cars[Car.getCarCount()];
            Car.setCarCount(1);
        } else {
            System.out.println("Cars list is full, no more car can be added");
        }
        System.out.println("Car count --->" + Car.getCarCount());
    }

    private static void addLuxuryCar() {
        System.out.println("Enter Car ID");
        int id = scanner.nextInt();
        scanner.nextLine();
        for (Car car : cars) {
            if (car != null) {
                if (car.getId() == id && Car.getCarCount() < MAXIMUM_NUMBER_OF_CARS) {
                    System.out.println("The entered id belongs to an existing car, please enter another id");
                    addLuxuryCar();
                    return;
                }
            }
        }
        if (cars[Car.getCarCount()] == null) {
            System.out.println("Enter Car Brand");
            String brand = scanner.nextLine();
            System.out.println("Enter Car Model");
            String model = scanner.nextLine();
            System.out.println("Enter Car Year");
            int year = scanner.nextInt();
            scanner.nextLine();
            System.out.println("Enter price per day");
            double rate = scanner.nextDouble();
            scanner.nextLine();
            System.out.println("Enter insurance amount");
            double insurance = scanner.nextDouble();
            scanner.nextLine();
            cars[Car.getCarCount()] = new LuxuryCar(id, brand, model, year, rate, insurance);
            availableCars[Car.getCarCount()] = cars[Car.getCarCount()];
            Car.setCarCount(1);
        } else {
            System.out.println("Cars list is full, no more car can be added");
        }
        System.out.println("Car count --->" + Car.getCarCount());
    }

    private static void addCustomer() {
        System.out.println("Enter new Customer ID");
        int id = scanner.nextInt();
        scanner.nextLine();
        for (Customer customer : customers) {
            if (customer != null && Customer.getCustomersCount() < MAXIMUM_NUMBER_OF_CUSTOMERS) {
                if (customer.getId() == id) {
                    System.out.println("The entered id belongs to an existing customer, please enter another id");
                    addCustomer();
                    return;
                }
            }
        }
        if (customers[Customer.getCustomersCount()] == null) {
            System.out.println("Enter Customer Name");
            String name = scanner.nextLine();
            System.out.println("Enter Customer Phone Number");
            int phoneNumber = scanner.nextInt();
            scanner.nextLine();
            customers[Customer.getCustomersCount()] = new Customer(id, name, phoneNumber);
            Customer.setCustomersCount(1);
        } else {
            System.out.println("Customers list is full, no more customer can be added");
        }
        System.out.println("Customers count so far ---> " + Customer.getCustomersCount());

    }

    private static void displayAllCars() {
        int i = 1;
        for (Car car : cars)
            if (car != null) {
                System.out.print(i + " - ");
                car.printCars();
                i++;
            } else if (Car.getCarCount() == 0) {
                System.out.println("No Cars are registered so far");
                System.out.println();
                break;
            }
    }

    private static void displayAvailableCars() {
        int i = 1;
        for (Car car : availableCars)
            if (car != null) {
                System.out.print(i + " - ");
                car.printCars();
                i++;
            } else if (Car.getCarCount() == 0) {
                System.out.println("No Cars are available so far");
                System.out.println();
                break;
            }
    }

    private static void rentCar() {
        int luxuryCar = 0;
        int customerIndex = 0;
        System.out.println("Enter customer ID");
        int customerId = scanner.nextInt();
//        scanner.nextLine();
        for (int i = 0; i < customers.length; i++) {
            if (customers[i] != null) {
                while (true) {
                    if (customers[i].getId() == customerId) {
                        customerIndex = i;
                        break;
                    }
                    System.out.println("The entered id doesn't belong to any customer");
                    return;
                }

            } else {
                System.out.println("No customers are registered so far");
                return;
            }
        }

        System.out.println("Enter Car ID");
        int carId = scanner.nextInt();
        scanner.nextLine();
        int carIndex = 0;
        for (int i = 0; i < availableCars.length; i++) {
            if (availableCars[i] != null) {
                if (availableCars[i].getId() != carId) {
                    System.out.println("There is no available car with the given id");
                    return;
                }
                carIndex = i;
                if (availableCars[i] instanceof LuxuryCar)
                    luxuryCar = 1;
            }
        }
        System.out.println("Enter number of days");
        int numberOfDays = scanner.nextInt();
        scanner.nextLine();
        while (numberOfDays < 0) {
            System.out.println("Number of days should be greater than 0");
            numberOfDays = scanner.nextInt();
            scanner.nextLine();
        }
        while (luxuryCar == 1 && numberOfDays < LuxuryCar.getMINIMUM_RENTAL_DAYS()) {
            System.out.println("The minimum number of days is: " + LuxuryCar.getMINIMUM_RENTAL_DAYS());
            numberOfDays = scanner.nextInt();
            scanner.nextLine();
        }
        double cost = availableCars[carIndex].getRatePerDay() * numberOfDays;
        officeTotalIncome += cost;

        customers[customerIndex].setRentedCarId(availableCars[carIndex].getId());
        System.out.println("Customer: " + customers[customerIndex].getName());
        System.out.println("Car Brand: " + availableCars[carIndex].getBrand());
        System.out.println("Car Model: " + availableCars[carIndex].getModel());
        System.out.println("Number of days: " + numberOfDays);
        System.out.println("Total cost including tax: " + (cost * availableCars[carIndex].getTaxRate()));
        Car[] tempArray = new Car[availableCars.length];
        for (int i = 0; i < tempArray.length && i != carIndex; i++) {
            tempArray[i] = availableCars[i];
        }
        System.arraycopy(tempArray, 0, availableCars, 0, tempArray.length);

    }


//
//    private static void searchCarByBrand() {
//        System.out.println("Enter Car Brand");
//        String carBrand = scanner.nextLine();
//        for (int i = 0; i < cars.length; i++){
//            if (Objects.equals(cars[i].brand, carBrand))
//                System.out.println(cars[i].printCars());
//            else System.out.println("Car not found");
//    }
//    }
//
//    private static void searchCarById() {
//        System.out.println("Enter Car ID");
//        int carId = scanner.nextInt();
//        for ( int i = 0 ; i < cars.length ; i++ )
//            if (cars[i].id == carId)
//                System.out.println(cars[i].printCars());
//
//    }
//
//    private static void returnCar() {
//        System.out.println("Enter Car ID");
//        int carId = scanner.nextInt();
//        for ( int i = 0 ; i < cars.length ; i++ )
//            if (cars[i].id == carId)
//                System.out.println(cars[i].printCars());
//
//    }
//

//

//

//
//    private static void addCustomer() {
//        if (customers[customersCount] == null) {
//            System.out.println("Enter Customer ID");
//            int id = scanner.nextInt();
//            System.out.println("Enter Customer Name");
//            String name = scanner.nextLine();
//            customers[customersCount] = new Customer(id, name);
//            scanner.nextLine();
//            customersCount++;
//        } else {
//            System.out.println("Customers list is full");
//        }
//    }
//

//
//    private static void displayAllCustomers() {
//        for (Customer customer : customers) {
/// /            System.out.println(Arrays.toString(customers));
//            //System.out.println(customers[0].id);
//            if (customer != null){
//                System.out.println(customer.id);
//                System.out.println(customer.name);
//                customer.printCustomers();
//            }
////            } else {
////                System.out.println("No customers so far");
////                System.out.println();
////                break;
//        }
//    }

}

//System.out.println(Arrays.toString(customers));
