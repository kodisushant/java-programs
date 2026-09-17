public class store {
    public static void main(String[] args) {
        customer c1 = new customer("sushant",5000.0);
        product p1 = new product("jam", 50.0, 1);
        product p2 = new product("sauce", 50.0, 2);
        product p3 = new product("butter", 70.0, 1);
        c1.add(p1);
        System.out.println("Added p1");
        c1.add(p2);
        System.out.println("Added p2");
        c1.add(p3);
        System.out.println("Added p3");
        System.out.println("view cart");
        c1.displayCart();
        System.out.println("removing p1");
        c1.deleteItem(p1);
        System.out.println("cart after removing p1");
        c1.displayCart();
        // double c1Total = c1.totalCalc(c1.cart);
        // System.out.println("Total: "+c1Total);
        System.out.println("Checking out");
        c1.Checkout();
        // c1.CancelOrder();
        c1.Recieved();
        // c1 = new customer("sushant", 0)
        
    }
}
