import java.util.*;
class Registration {
    private Basket basket;
    private Offering offering;
    private List<BasketEntry> entries;

    public Registration(Basket basket, Offering offering) {
        this.basket = basket;
        this.offering = offering;
        this.entries = new ArrayList<>();
    }

    public Basket getBasket() {
        return basket;
    }

    public Offering getOffering() {
        return offering;
    }

    public List<BasketEntry> getEntries() {
        return entries;
    }

    public void addEntry(BasketEntry entry) {
        entries.add(entry);
    }
}