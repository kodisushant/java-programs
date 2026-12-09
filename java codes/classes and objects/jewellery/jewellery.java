class jewellery{
    String material;
    double karat;
    double weight;
    String brand;
    String accessoryType;
    double price;

    void displayDetails() {
        System.out.println("Material: " + material);
        System.out.println("Karat: " + karat);
        System.out.println("Weight: " + weight + " grams");
        System.out.println("Brand: " + brand);
        System.out.println("Accessory Type: " + accessoryType);
        System.out.println("Price: $" + price);
    }
    
     void applyDiscount(double discountPercentage) {
        double discountAmount = price * (discountPercentage / 100);
        price -= discountAmount;
     }

     void CalculatePrice() {
        // This method will be overridden in subclasses
     }
}