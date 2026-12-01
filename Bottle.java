public class Bottle {
    private int capacity;
    private int currentAmount;

    public Bottle(int maxAmount) {
        capacity = maxAmount;
        currentAmount = maxAmount;
    }

    public int updateAmount(int amount) {
        currentAmount -= amount;

        if (currentAmount < capacity * 0.25) {
            currentAmount = capacity;
        }

        return currentAmount;
    }

    public int getAmount() {
        return currentAmount;
    }
}