public abstract class Animal {
    protected final String name;
    private static int count;

    public Animal(String name) {
        this.name = name;
        count++;
    }

    public void run(int distance) {
        if (distance <= 0) {
            System.out.println("Distance has to be positive!");
        } else if (getMaxRunDistance() == 0) {
            System.out.println(name + " can't run at all!");
        } else if (distance <= getMaxRunDistance()) {
            System.out.println(name + " has run for " + distance + " meters!");
        } else {
            System.out.println(name + " can't run for this long...");
        }
    }

    public void swim(int distance) {
        if (distance <= 0) {
            System.out.println("Distance has to be positive!");
        } else if (getMaxSwimDistance() == 0) {
            System.out.println(name + " can't swim at all!");
        } else if (distance <= getMaxSwimDistance()) {
            System.out.println(name + " has swum for " + distance + " meters!");
        } else {
            System.out.println(name + " can't swim for this long...");
        }
    }

    public String getName() {
        return name;
    }

    public static int getCount() {
        return count;
    }

    protected abstract int getMaxRunDistance();
    protected abstract int getMaxSwimDistance();
}