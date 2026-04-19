import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class VehicleRentalSystem {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        List<Vehicle> rentedVehicles = new ArrayList<>();

        String carModel;
        int numberOfDays;

        String bikeBrand;
        int numberOfHours;

        String truckType;
        int numberOfWeeks;

        int userOption = 0;
        int index = 0;

        do {
            try {
                System.out.print("\nVehicle Rental System\n1. Rent a Car\n2. Rent a Bike\n3. Rent a Truck\n4. View Rented Vehicles\n5. Exit\n\nEnter your choice: ");
                userOption = scanner.nextInt();
                if(userOption > 5 || userOption <= 0){
                    throw new InputMismatchException();
                }
                switch (userOption){
                    case 1:
                        System.out.print("Enter Car Model: ");
                        scanner.nextLine();
                        carModel = scanner.nextLine();
                        System.out.print("Enter Rental Days: ");
                        numberOfDays = scanner.nextInt();
                        rentedVehicles.add(new Car(carModel, numberOfDays));
                        rentedVehicles.get(index).displayDetails();
                        index++;
                        break;

                    case 2:
                        System.out.print("Enter Bike Brand: ");
                        scanner.nextLine();
                        bikeBrand = scanner.nextLine();
                        System.out.print("Enter Rental Hours: ");
                        numberOfHours = scanner.nextInt();
                        rentedVehicles.add(new Bike(bikeBrand, numberOfHours));
                        rentedVehicles.get(index).displayDetails();
                        index++;
                        break;

                    case 3:
                        System.out.print("Enter Truck Type: ");
                        scanner.nextLine();
                        truckType = scanner.nextLine();
                        System.out.print("Enter Rental Weeks: ");
                        numberOfWeeks = scanner.nextInt();
                        rentedVehicles.add(new Truck(truckType, numberOfWeeks));
                        rentedVehicles.get(index).displayDetails();
                        index++;
                        break;

                    case 4:
                        System.out.println("Rented Vehicles: ");
                        for (Vehicle rentedVehicle : rentedVehicles) {
                            rentedVehicle.displayDetails();
                        }
                        break;

                    case 5:
                        System.out.println("Thank you for using the Vehicle Rental System! ");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Please Enter an integer option with in the specified range of options.");
                scanner.nextLine();
            }
        }while(userOption != 5);
    }
}
