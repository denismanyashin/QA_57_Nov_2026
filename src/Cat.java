public class Cat extends Animal implements Eater {

    private static final int MAX_RUN_DISTANCE = 200;
    private static final int MAX_SWIM_DISTANCE = 0;
    private static final int MINIMUM_APPETITE = 10;
    private static final int DEFAULT_APPETITE = 50;

    private static int count = 0;

    private final int appetite;

    private boolean satiated = false;

    public Cat(String name) {
        this(name, DEFAULT_APPETITE);
    }

    public Cat(String name, int appetite) {
        super(name);
        this.appetite = Math.max(appetite, MINIMUM_APPETITE);
        count++;
    }

    @Override
    protected int getMaxRunDistance() {
        return MAX_RUN_DISTANCE;
    }

    @Override
    protected int getMaxSwimDistance() {
        return MAX_SWIM_DISTANCE;
    }

    public boolean isSatiated() {
        return satiated;
    }

    public static int getCount() {
        return count;
    }

    @Override
    public void eat(Bowl bowl) {
        if (satiated) {
            System.out.println(name + " is already full!");
            return;
        }

        if (bowl.consumeFood(appetite)) {
            satiated = true;
            System.out.println(name + " is no longer hungry!");
        } else {
            System.out.println("There is not enough food in the bowl for " + name + " to eat!");
        }
    }
}