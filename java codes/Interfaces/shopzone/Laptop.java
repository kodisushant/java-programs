public class Laptop extends ElectronicProduct implements Shipable {
    private String processor;
    private String ram;

    Laptop(String productId,String productName, String brand , double price , int qty,Manufacturer manufacturer,String warrantyPeriod,double powerConsumption,String processor,String ram){
        super( productId, productName,  brand ,  price ,  qty, manufacturer, warrantyPeriod, powerConsumption);
        this.processor = processor;
        this.ram = ram;
        applyFestivalOffer();

    }
    @Override 
    public double calculateDiscount(){ return 10; }

    public double calculateTax() { return 18; }
    public double calculateDeliveryCharge() { return 500; }
    public int getReturnPeriod() { return 15; }
    public void applyFestivalOffer() { festivalDiscountPercent = 5; }

    public void displayProductDetails() {
        System.out.println("Laptop: " + getProductName() + " | " + getPrice());
    }

    public String getDescription() {
        return getBrand() + " " + getProductName() + " | " + processor
                + " | " + ram + " RAM | " + getWarrantyPeriod() + " Warranty";
    }

    public String getPostPurchaseMessage() {
        return "Please register your warranty within 30 days.";
    }

    public Product copy() {
        return new Laptop(getProductId(), getProductName(), getBrand(), getPrice(),
                getAvailableQuantity(), getManufacturer().copy(), getWarrantyPeriod(),
                getPowerConsumption(), processor, ram);
    }

    public String toString() {
        return "Laptop { " + electronicString() + ", processor='" + processor
                + "', ram='" + ram + "' }";
    }

     
    public void prepareForShipment(){
        System.out.println("This is ready to be shipped");
    }
}
