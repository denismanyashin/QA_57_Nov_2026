public class Product {
    private String name;
    private String manufacturingDate;
    private String manufacturer;
    private String manufacturingCountry;
    private double price;
    private boolean isReserved;

    public Product(String name, String manufacturingDate, String manufacturer, String manufacturingCountry, double price, boolean isReserved) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.manufacturingDate = manufacturingDate;
        this.manufacturingCountry = manufacturingCountry;
        this.price = price;
        this.isReserved = isReserved;
    }

    public void printInfo() {
        System.out.println(name + " info:");
        System.out.println("Made in " + manufacturingCountry + " by " + manufacturer + " on " + manufacturingDate);
        System.out.println("Priced at " + price + ", currently " + (isReserved ? "reserved" : "unreserved"));
    }
}
