public class Bike implements Vehicle{
    private String brand;
    private int hour;
    private final double hourlyRate = 10;

    public Bike(String brand, int hour) {
        this.brand = brand;
        this.hour = hour;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    @Override
    public double calculateRentalCost() {
        return hour * hourlyRate;
    }

    @Override
    public void displayDetails() {
        System.out.println("Bike Brand: " + brand + "\nHourly Rental Rate: $" + hourlyRate + "\nRental Cost: $" + calculateRentalCost());
    }

    public double getHourlyRate() {
        return hourlyRate;
    }
}
