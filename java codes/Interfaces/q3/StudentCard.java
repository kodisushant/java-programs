// ... Step 3: Write the class StudentCard
// ... It implements both Payable and EntryPass.
// ... - Private fields: rollNo (String), balance (double), attendance (int)
// ... - A constructor that takes rollNo and balance
// ... - pay(amount): if the amount is not valid (use Payable.isValidAmount) or is more than the balance, print "Payment fa
// ... iled" and return false. Otherwise, reduce the balance, print "Paid " followed by the amount, and return true.


// ... - canEnter(place): return true only for "LIBRARY" and "LAB"


// ... - Its own methods, which are not in any interface: markPresent() adds 1 to attendance, and getAttendance() returns a
// ... ttendance
public class StudentCard implements Payable,EntryPass {
    private String rollNo;
    private double balance; 
    private int attendance; 

    StudentCard(String rollNo,double balance){
        this.rollNo = rollNo ; 
        this.balance = balance;
        this.attendance = 0;
    }


    public boolean pay(double amount){
        if(!Payable.isValidAmount(amount) || amount>balance){
            System.out.println("Payment Failed");
            return false;
        }
        else{
            balance -= amount; 
            System.out.println("Paid amount:"+amount);
            System.out.println("Balnce:"+balance);
            return true;
        }
    }

    // ... - canEnter(place): return true only for "LIBRARY" and "LAB"
    public boolean canEnter(String place){
        if(place.equals("LIBRARY") || place.equals("LAB"))
            return true;
        else
            return false;
    }
    // Its own methods, which are not in any interface: markPresent() adds 1 to attendance, and getAttendance() returns attendance
    
    public void markPresent(){
        attendance+=1;
    }

    public int getAttendance(){
        return attendance;
    }

    public double getBalance(){
        return balance;
    }

}