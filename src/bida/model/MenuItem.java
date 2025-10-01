package bida.model;

public class MenuItem {
    private String id;
    private String name;
    private double price;
    private String type; // Drink / Food

    public MenuItem(String id, String name, double price, String type) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.type = type;
    }

    // getter
    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getType() { return type; }

    @Override
    public String toString() {
        return name + " - " + price + " VND";
    }
}
