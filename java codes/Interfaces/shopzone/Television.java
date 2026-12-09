class Television extends ElectronicProduct implements Shipable {
    Television(String id, String name, String brand, double price, int qty,
               Manufacturer manufacturer, String warranty, double power) {
        super(id, name, brand, price, qty, manufacturer, warranty, power);
        applyFestivalOffer();
    }

    public double calculateDiscount() { return 8; }
    public double calculateTax() { return 18; }
    public double calculateDeliveryCharge() { return 800; }
    public int getReturnPeriod() { return 10; }
    public void applyFestivalOffer() { festivalDiscountPercent = 3; }
    public void displayProductDetails() { System.out.println("Television: " + getProductName()); }
    public String getDescription() { return getBrand() + " " + getProductName() + " | " + getWarrantyPeriod() + " Warranty"; }
    public String getPostPurchaseMessage() { return "Handle the television carefully during installation."; }
    public Product copy() {
        return new Television(getProductId(), getProductName(), getBrand(), getPrice(),
                getAvailableQuantity(), getManufacturer().copy(), getWarrantyPeriod(), getPowerConsumption());
    }

    public void prepareForShipment(){
        System.out.println("This is ready to be shipped");
    }
}