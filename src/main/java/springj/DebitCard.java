package springj;

public class DebitCard implements PaymentService{
    @Override
    public void pay(double amount){
        System.out.println("Payment of " + amount + " made using Debit Card.");
    }
}
