class Customer {
    String name;
    double balance;
    jewellery[] purchasedItems = new jewellery[10];
    int itemCount = 0;

    Customer(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void buy(jewellery item) {
        if (itemCount == purchasedItems.length) {
            System.out.println("Cannot buy more items.");
            return;
        }
        if (balance < item.price) {
            System.out.println(name + " doesn't have enough balance to buy this item.");
            return;
        }
        balance -= item.price;
        purchasedItems[itemCount] = item;
        itemCount++;
        System.out.println(name + " bought " + item.accessoryType);
    }

    void printBill() {
        System.out.println("----- BILL -----");
        System.out.println("Customer: " + name);
        double total = 0;
        for (int i = 0; i < itemCount; i++) {
            jewellery item = purchasedItems[i];
            System.out.println((i + 1) + ") " + item.accessoryType + " - " + item.material + " - $" + item.price);
            total += item.price;
        }
        System.out.println("----------------");
        System.out.println("Total: $" + total);
        System.out.println("Remaining Balance: $" + balance);
    }
}