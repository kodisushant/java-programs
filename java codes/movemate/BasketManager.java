import java.util.*;
class BasketManager {
    private List<Basket> baskets;

    public BasketManager() {
        this.baskets = new ArrayList<>();
    }

    public void addBasket(Basket basket) {
        baskets.add(basket);
    }

    public Basket getBasket(int index) {
        return baskets.get(index);
    }

    public void removeBasket(int index) {
        baskets.remove(index);
    }
}
