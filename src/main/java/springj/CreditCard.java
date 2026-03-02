package springj;

public class CreditCard implements PaymentService{
    @Override
    public void pay(double amount){
        System.out.println("Payment of " + amount + " made using Credit Card.");
    }
}
