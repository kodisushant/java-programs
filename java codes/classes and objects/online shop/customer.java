// import java.util.*;
public class customer {
    orders o;
    String name;
    double balance;
    product[] cart;
    byte cart_index=0;
    String c_rank;
    int ordercount = 0;
    customer(String name,double balance){
        this.name = name;
        this.balance = balance;
         cart = new product[100];
        }
        void add(product p){
            if(cart==null){
                cart = new product[100];
                
        }
        cart[cart_index]=p;
        cart_index++;
        
    }
    void displayCart(){
        for(int i=0;i<cart_index;i++){
            System.out.println(cart[i].name);
            System.out.println(cart[i].cost);
            System.out.println(cart[i].qty);
        }
    }
    void deleteItem(product p){
        for(int i=0;i<cart_index;i++){
            if(p.name==cart[i].name ){
                int deleteIndex = i;
                while(deleteIndex < cart_index){
                    cart[deleteIndex]=cart[deleteIndex+1];
                    deleteIndex++;
                }
                cart_index--;
            }
        }
    }
    double totalCalc(product[] cart){
        double total = 0.0;
        for(int i =0;i<cart_index;i++){
          double cost = cart[i].cost * cart[i].qty; 
            total +=cost;
        }
        return total;
    }
    void Checkout(){
        
        System.out.println("Transaction over");
        System.out.println("Thank you for placing order");
        o = new orders(cart , this);

        o.orderInfo();
        ordercount++;
        this.cart = null;
    }
    void CancelOrder(){
        if(o.status=="to be delivered"){
            o.cancelOrder();
            ordercount--;
        }
    }
    void Recieved(){
        o.recieved();
    }
    void Return(){
        o.returnOrder();
        ordercount--;
    }

    void CustomerStatus(){
        if(this.ordercount>3 && this.ordercount<5){
            this.c_rank = "silver";
            System.out.println("You are a silver customer");
        }
        else if(this.ordercount>5 ){
            this.c_rank = "Gold";
            System.out.println("You are a gold customer");
        }
        else 
            System.out.println("No Rank");
    }
}
