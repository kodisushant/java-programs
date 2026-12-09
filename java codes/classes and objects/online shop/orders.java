import java.util.*;
public class orders {
    product[] cart;
    int orderId;
    customer c;
    String status;
    byte cart_index;
    double total;
    // ArrayList<orders> orderHistory;
    orders(product[] cart , customer c){
        this.cart = cart ; 
        this.c = c;
        this.cart_index = c.cart_index;
        this.orderId = (int)(Math.random())*1000;
        this.total = c.totalCalc(cart);
        // this.orderHistory = this;
    }

    void orderInfo(){
        this.status = "to be delivered";
        System.out.println(this.orderId);
        System.out.println(this.c.name);
        for(int i =0;i<cart_index;i++){
            System.out.println(cart[i].name);
            System.out.println(cart[i].cost);
            System.out.println(cart[i].qty);
        }
        System.out.println("Total: "+total);
        System.out.println();
        
    }
    void cancelOrder(){
        System.out.println("Order cancelled....");
        this.status = "cancelled";
    }

    void recieved(){
        System.out.println("Order sucessfully delivered");
        this.status = "delivered";
    }
    void returnOrder(){
        // System.out.println();
        if(this.status == "delivered"){
            System.out.println("You can return the order.");
            this.status = "returned";
        }
    }

}
