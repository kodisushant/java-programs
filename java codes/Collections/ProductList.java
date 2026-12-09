import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class PriceComparator implements Comparator {
    @Override
    public int compare(Object arg0, Object arg1) {
        Product p = (Product) arg0;
        Product p1 = (Product) arg1;
        return (int) (p.price - p1.price);
    }
}

class NameComparator implements Comparator{
    @Override 
    public int compare(Object arg0, Object arg1){
        Product p = (Product) arg0; 
        Product p1 = (Product) arg1; 

        return  (int)p.name.charAt(0) - (int)p1.name.charAt(0);
    }
}

class CatComparator implements Comparator{
    @Override 
    public int compare(Object arg0, Object arg1){
        Product p = (Product) arg0; 
        Product p1 = (Product) arg1; 

        return  (int)p.category.charAt(0) - (int)p1.category.charAt(0);
    }
}



class Product implements Comparable {
    int pid;
    static int counter = 0;
    String name;
    float price;
    String category;
    int stock;

    Product(String name, float price, String category, int stock) {
        this.name = name;
        this.category = category;
        this.stock = stock;
        this.price = price;
        this.pid = counter++;
    }

    public String toString() {
        return pid + " " + name + " " + price;
    }

    @Override
    public int compareTo(Object arg0) {
        Product p = (Product) arg0;

        return this.pid - p.pid;
    }

}

public class ProductList {
    public static void main(String[] args) {
        Product p = new Product("ring", 23000.0f, "jewellery", 1000);
        Product p1 = new Product("necklace", 33000.0f, "jewellery", 100);
        Product p2 = new Product("colgate", 230.0f, "home essentials", 2000);
        Product p3 = new Product("hammer", 23000.0f, "home essentials", 10);
        Product p4 = new Product("phone", 43000.0f, "electronics", 1300);

        List cart = new ArrayList();
        cart.add(p4);
        cart.add(p3);
        cart.add(p2);
        cart.add(p1);
        cart.add(p);
        System.out.println(cart);

        System.out.println("Sort by pid:");
        Collections.sort(cart);
        System.out.println(cart);
        
        System.out.println("Sort by Price");
        Collections.sort(cart, new PriceComparator());
        System.out.println(cart);
        
        System.out.println("Sort by Name");
        Collections.sort(cart, new NameComparator());
        System.out.println(cart);
        
        System.out.println("Sort by Category");
        Collections.sort(cart, new CatComparator());
        System.out.println(cart);



    }
}




