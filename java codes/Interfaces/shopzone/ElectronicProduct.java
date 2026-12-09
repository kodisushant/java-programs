abstract class ElectronicProduct extends Product{
    private Manufacturer manufacturer;
    private String warrantyPeriod;
    private double powerConsumption;

    ElectronicProduct(String productId,String productName, String brand , double price , int qty,Manufacturer manufacturer,String warrantyPeriod,double powerConsumption){
        super( productId, productName,  brand ,  price ,  qty);
        this.warrantyPeriod = warrantyPeriod;
        this.manufacturer = manufacturer; 
        this.powerConsumption = powerConsumption;
    }

    public Manufacturer getManufacturer(){ return manufacturer; }
    public String getWarrantyPeriod() { return warrantyPeriod; }
    public double getPowerConsumption() { return powerConsumption; }

        public void setManufacturer(Manufacturer manufacturer) { this.manufacturer = manufacturer; }

    protected String electronicString(){
        return commonString() + ", manufacturer='" + manufacturer
                + "', warranty='" + warrantyPeriod
                + "', power=" + powerConsumption + "W";
    }
}