package comp;

import org.springframework.stereotype.Component;

@Component(value = "upi")
public class Upi implements Payment{
    public void makePayment(double amount){
        System.out.println("Payment of " + amount + " made using UPI.");
    }
}
