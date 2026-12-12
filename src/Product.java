public class Product {
    private String _name;
    private String _manufacturer;
    private String _manufacturingDate;
    private String _manufacturingCountry;
    private double _price;
    private boolean _isReserved;

    public Product(String name, String manufacturingDate, String manufacturer, String manufacturingCountry, double price, boolean isReserved) {
        _name = name;
        _manufacturer = manufacturer;
        _manufacturingDate = manufacturingDate;
        _manufacturingCountry = manufacturingCountry;
        _price = price;
        _isReserved = isReserved;
    }

    public void printInfo() {
        System.out.println(_name + " info:");
        System.out.println("Made in " + _manufacturingDate + " by " + _manufacturer + " in " + _manufacturingDate);
        System.out.println("Priced at " + _price + ", currently " + (_isReserved ? "" : "un") + "reserved");

    }
}
