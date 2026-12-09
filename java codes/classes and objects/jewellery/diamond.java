class diamond extends jewellery {
    String shape;
    double currentDiamondPricePerCarat = 500000; // Example price per carat
    
    diamond(String shape, String color, double weight, double price) {
        this.shape = shape;

    }
    
    
    void calculatePrice() {
        price = weight * currentDiamondPricePerCarat*(karat / 24); 
    }
}
