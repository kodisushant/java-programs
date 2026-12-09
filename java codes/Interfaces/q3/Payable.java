// An abstract method boolean pay(double amount)
// ... - An abstract method double getBalance()
// ... - A static method isValidAmount(double amount) that returns true only if the amount is more than 0 and not more than
// ...  2000
// ... - A default method showBalance() that prints "Balance left: " followed by getBalance()
interface Payable{

    abstract boolean pay(double amount);
    abstract double getBalance();
    static boolean isValidAmount(double amount){
        if(amount>0 && amount <=2000){
            return true; 
        }
        else
            return false;
    }
    default void showBalance(){
        System.out.println("Balance left: "+getBalance());
    } 

}