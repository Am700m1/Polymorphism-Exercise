public class Car implements Vehicle{
    private String model;
    private int days;
    private final double dailyRate = 50;


    public Car(String model, int days) {
        this.model = model;
        this.days = days;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    @Override
    public double calculateRentalCost() {
        return days * dailyRate;
    }

    @Override
    public void displayDetails() {
        System.out.println("Car Model: " + model + "\nDaily Rental Rate: $" + dailyRate + "\nRental Cost: $" + calculateRentalCost() );
    }

    public double getDailyRate() {
        return dailyRate;
    }
}
