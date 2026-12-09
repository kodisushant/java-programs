public class Main {
    public static void main(String[] args) {
        gold ring = new gold("Gold", 22, 10, "Tanishq", "Ring");
        ring.calculatePrice();

        silver chain = new silver("Silver", 24, 20, "Local", "Chain");
        chain.calculatePrice();

        Customer sushant = new Customer("Sushant", 700000);
        sushant.buy(ring);
        sushant.buy(chain);

        sushant.printBill();
    }
}