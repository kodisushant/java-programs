class gold extends jewellery{

    double GoldPricePerWeight = 50000;

    public gold(String material, double karat, double weight, String brand, String accessoryType) {
        this.material = material;
        this.karat = karat;
        this.weight = weight;
        this.brand = brand;
        this.accessoryType = accessoryType;
    }
    void calculatePrice(){
        
        price = weight * GoldPricePerWeight * (karat / 24); 
    }
    

    void DisplayPrice(){
        System.out.println(price);
    }
}
