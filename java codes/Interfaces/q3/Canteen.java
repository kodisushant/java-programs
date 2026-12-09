/*
tep 4: Write two service classes
... - Canteen, with a static method buy(Payable card, double amount). 
It calls pay() and then showBalance().
... - Gate, with a static method check(EntryPass card, String place). 
It prints "Entry allowed to " or "Entry denied to
... " followed by the place.
...
... Note: Canteen accepts a Payable, not a StudentCard. Gate accepts an EntryPass, not a StudentCard.
...
...
*/
public class Canteen {
    static void buy(Payable card,double amount){
        card.pay(amount);
        card.showBalance();
    }    
}
