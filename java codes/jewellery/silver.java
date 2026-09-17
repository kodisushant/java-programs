class silver extends jewellery{
    double SilverPricePerWeight = 10000;

    public silver(String material, double karat, double weight, String brand, String accessoryType) {
        this.material = material;
        this.karat = karat;
        this.weight = weight;
        this.brand = brand;
        this.accessoryType = accessoryType;
    }
    void calculatePrice(){
        
        price = weight * SilverPricePerWeight * (karat / 24); 
    }

    void DisplayPrice(){
        System.out.println(price);
    }
}
