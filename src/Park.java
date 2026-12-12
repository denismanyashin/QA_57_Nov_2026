public class Park {
    public class Ride {
        private String name;
        private String opensAt;
        private String closesAt;
        private double price;

        public Ride(String name, String opensAt, String closesAt, double price) {
            this.name = name;
            this.opensAt = opensAt;
            this.closesAt = closesAt;
            this.price = price;
        }

        public void printInfo() {
            System.out.println(name + " is open from " + opensAt + " to " + closesAt + " and is priced at " + price);
        }
    }

    private String name;
    private Ride[] rides;
    private int currentRidesCount;

    public Park(String name, int maxRidesCount) {
        this.name = name;
        this.rides = new Ride[maxRidesCount];
    }

    public void addRide(String name, String opensAt, String closesAt, double price) {
        if (currentRidesCount < rides.length) {
            rides[currentRidesCount++] = new Ride(name, opensAt, closesAt, price);
        }
    }

    public void printRideInfo(int i) {
        if (i >= 0 && i < currentRidesCount) {
            rides[i].printInfo();
        }
    }

    public void printRideInfo(String name) {
        for (int i = 0; i < currentRidesCount; i++) {
            if (rides[i].name.equalsIgnoreCase(name)) {
                rides[i].printInfo();
                return;
            }
        }
    }
}
