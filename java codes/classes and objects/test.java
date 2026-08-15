public class test {

    public static void main(String[] args) {
        Customer c1 = new Customer();
        
        // BankAccount a3 = new BankAccount();

        c1.name = "abc"; 
        c1.age = 22; 
        c1.phone = 123456789; 
        c1.acc.acc_num = 789456; 
        c1.acc.acc_name = c1.name; 
        c1.acc.balance = 5000; 
        
        // System.out.println(c1.name+c1.acc.balance);

        Customer c2 = new Customer();
         c2.name = "xyz"; 
        c2.age = 20; 
        c2.phone = 123456555; 
        c2.acc.acc_num = 789123; 
        c2.acc.acc_name = c2.name; 
        c2.acc.balance = 2000; 
                // System.out.println(c2.name+c2.acc.balance);

         c2.acc.displayBalance();
        c2.acc.deposit(2000);
        c2.acc.displayBalance();

        c1.acc.displayBalance();
        c1.acc.withdraw(1500);
        c1.acc.displayBalance();

    }
}
