class Laptop {
    private String brand;
    private String model;
    private double price;
    private int ramSize;

    public Laptop() {
        this.brand = "Unknown";
        this.model = "Generic Model";
        this.price = 0.0;
        this.ramSize = 4;
    }

    
    public Laptop(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.price = 0.0;
        this.ramSize = 4;
    }

    public Laptop(String brand, String model, double price, int ramSize) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.ramSize = ramSize;
    }


    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: $" + price);
        System.out.println("RAM Size: " + ramSize + " GB");
        System.out.println();
    }

  
    public static void main(String[] args) {
        Laptop laptop1 = new Laptop();
        System.out.println("Laptop 1:");
        laptop1.displayDetails();

        Laptop laptop2 = new Laptop("Delenova", "Model 6");
        System.out.println("Laptop 2 :");
        laptop2.displayDetails();

        Laptop laptop3 = new Laptop("Apple", "Ideapad Pro", 6969.99, 16);
        System.out.println("Laptop 3:");
        laptop3.displayDetails();
    }
}
