package question5_polymorphism;

public class CarLoan {
    // Attributes
    private int id;
    private String type;
    private double amount;
    private String name;
    private String carLien;  // Additional attribute for car lien

    // Constructor
    public CarLoan(int id, String type, double amount, String name, String carLien) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.name = name;
        this.carLien = carLien;
    }

    // Getter and Setter methods
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCarLien() { return carLien; }
    public void setCarLien(String carLien) { this.carLien = carLien; }

    // Display method
    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Type: " + type);
        System.out.println("Amount: " + amount);
        System.out.println("Name: " + name);
        System.out.println("Car Lien: " + carLien);
        System.out.println("------------------------");
    }
}
