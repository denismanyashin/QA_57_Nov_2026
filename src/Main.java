public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];
        products[0] = new Product("Samsung S25", "01.02.2025", "Samsung", "Korea", 5599, true);
        products[1] = new Product("Xiaomi 17", "03.05.2026", "Xiaomi", "China", 3999, false);
        products[2] = new Product("Motorola Edge 50", "13.09.2024", "Motorola", "China", 4799, true);
        products[3] = new Product("iPhone 15", "20.07.2024", "Apple", "China", 9599, true);
        products[4] = new Product("Pixel 9", "20.07.2025", "Google", "Vietnam", 7599, false);

        products[3].printInfo();

        Park myPark = new Park("SuperFunTime", 10);
        myPark.addRide("TestRide", "08:00", "22:00", 16.99);
        myPark.printRideInfo(0);
        myPark.addRide("FunRide3000", "08:00", "20:00", 25.99);
        myPark.printRideInfo("FunRide3000");
    }
}