abstract class Product{
    private final String productId;
    String productName; 
    String brand ; 
    double price; 
    int qty; 
        protected double festivalDiscountPercent;


    Product(String productId,String productName, String brand , double price , int qty){
        if (productId == null || productId.trim().isEmpty())
            throw new IllegalArgumentException("Product ID is required");


        this.productId = productId; 
        this.productName = productName; 
        this.brand = brand ; 
        this.price = price; 
        this.qty = qty; 
        

    }

    public final String getProductId(){ return productId;}
    public String getProductName(){ return productName; }
    public String getBrand() { return brand; }
    public double getPrice() { return price; }
    public int getAvailableQuantity() { return qty; }
    public double getFestivalDiscountPercent() { return festivalDiscountPercent; }

    public void setProductName(String productName) { this.productName = productName; }
    public void setBrand(String brand) { this.brand = brand; }
    public void setPrice(double price) { this.price = price; }
    public void setAvailableQuantity(int quantity) { this.qty = quantity; }

    public abstract void displayProductDetails();
    public abstract double calculateDiscount();
    public abstract double calculateTax();
    public abstract double calculateDeliveryCharge();
    public abstract int getReturnPeriod();
    public abstract void applyFestivalOffer();
    public abstract String getDescription();
    public abstract String getPostPurchaseMessage();
    public abstract Product copy();

    public double getDiscountAmount() {
        return price * calculateDiscount() / 100.0;
    }

    public double getFestivalDiscountAmount() {
        return price * festivalDiscountPercent / 100.0;
    }

    public double getTaxAmount() {
        return price * calculateTax() / 100.0;
    }

    public double getFinalPrice() {
        return price - getDiscountAmount() - getFestivalDiscountAmount()
                + getTaxAmount() + calculateDeliveryCharge();
    }

    protected String commonString() {
        return "productId='" + productId + "', name='" + productName
                + "', brand='" + brand + "', price=" + price
                + ", quantity=" + qty;
    }

    @Override 
    public boolean equals(Object obj){
        if(this == obj)    return true;
        if(obj == null || !(obj instanceof Product)) return false;
        Product other = (Product) obj;
        return productId.equals(other.productId);
    }

    @Override 
    public int hashCode(){
        return productId.hashCode();
    }

    

}