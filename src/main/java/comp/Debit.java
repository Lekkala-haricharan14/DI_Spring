package comp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component(value = "dc")
@Primary

public class Debit implements Payment{
    @Override
    public void makePayment(double amount){
        System.out.println("Payment of " + amount + " made using Debit Card.");
    }
}
