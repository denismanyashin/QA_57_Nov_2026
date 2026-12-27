public class Bowl {
    private int foodAmount;

    public Bowl(int amount) {
        foodAmount = Math.max(amount, 0);
    }

    public boolean consumeFood(int amount) {
        if (amount > 0 && foodAmount >= amount) {
            foodAmount -= amount;
            return true;
        }
        return false;
    }

    public boolean addFood(int amount) {
        if (amount > 0) {
            foodAmount += amount;
            return true;
        }
        return false;
    }

    public int getFoodAmount() {
        return foodAmount;
    }
}