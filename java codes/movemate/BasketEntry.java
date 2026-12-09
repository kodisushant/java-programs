class BasketEntry {
    private Offering offering;
    private int quantity;

    public BasketEntry(Offering offering, int quantity) {
        this.offering = offering;
        this.quantity = quantity;
    }

    public Offering getOffering() {
        return offering;
    }

    public int getQuantity() {
        return quantity;
    }
}