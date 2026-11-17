public class Bottle {
    private double capacity;
    private double currentAmount;

    public Bottle(double maxAmount) {
        capacity = maxAmount;
        currentAmount = maxAmount;
    }

    public double updateAmount(double amount) {
        currentAmount -= amount;
        
        if (currentAmount < capacity * 0.25) {
            currentAmount = capacity;
        }

        return currentAmount;
    }
}