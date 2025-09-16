/**
 * Product class stores info about a product.
 */
public class Product {
    private String name;
    private String description;
    private String ID;     // unique product ID, should not change
    private double cost;

    // Constructor with all fields
    public Product(String name, String description, String ID, double cost) {
        this.name = name;
        this.description = description;
        this.ID = ID;
        this.cost = cost;
    }

    // Overloaded constructor without description
    public Product(String name, String ID, double cost) {
        this(name, "", ID, cost);
    }

    // Getters
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getID() { return ID; }
    public double getCost() { return cost; }

    // Setters (no setter for ID since it shouldn't change)
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setCost(double cost) { this.cost = cost; }

    // Methods
    public String toCSV() {
        return name + "," + description + "," + ID + "," + cost;
    }

    public String toJSON() {
        return "{ \"name\":\"" + name + "\", " +
                "\"description\":\"" + description + "\", " +
                "\"ID\":\"" + ID + "\", " +
                "\"cost\":" + cost + " }";
    }

    public String toXML() {
        return "<Product>" +
                "<Name>" + name + "</Name>" +
                "<Description>" + description + "</Description>" +
                "<ID>" + ID + "</ID>" +
                "<Cost>" + cost + "</Cost>" +
                "</Product>";
    }

    @Override
    public String toString() {
        return name + " (" + ID + ") $" + cost;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Product)) return false;
        Product other = (Product) obj;
        return this.ID.equals(other.ID);
    }

    @Override
    public int hashCode() {
        return ID.hashCode();
    }
}