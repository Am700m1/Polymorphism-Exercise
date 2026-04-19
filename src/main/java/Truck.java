public class Truck implements Vehicle{
    private String type;
    private int week;
    private final double weeklyRate = 500;

    public Truck(String type, int week){
        this.type = type;
        this.week = week;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getWeek() {
        return week;
    }

    public void setWeek(int week) {
        this.week = week;
    }

    @Override
    public double calculateRentalCost() {
        return week * weeklyRate;
    }

    @Override
    public void displayDetails() {
        System.out.println("Truck Type: " + type + "\nWeekly Rental Rate: $" + weeklyRate + "\nRental Cost: $" + calculateRentalCost() );
    }

    public double getWeeklyRate() {
        return weeklyRate;
    }
}
