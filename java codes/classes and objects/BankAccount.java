public class BankAccount {
    long acc_num; 
    String acc_name; 
    double balance; 
    // String account_type ;

    void deposit(double dep){
        balance += dep;
    }

    void withdraw(double wtd){
        balance -= wtd;
    }

    void displayBalance(){
        System.out.println("Balance: "+balance);
    }
}
