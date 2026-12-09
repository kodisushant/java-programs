import java.util.*;
class Basket {
    private List<BasketEntry> entries;

    public Basket() {
        this.entries = new ArrayList<>();
    }

    public void addEntry(BasketEntry entry) {
        entries.add(entry);
    }

    public List<BasketEntry> getEntries() {
        return entries;
    }
}