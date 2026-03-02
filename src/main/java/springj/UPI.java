package springj;

public class UPI implements PaymentService{
    @Override
    public void pay(double amount){
        System.out.println("Payment of " + amount + " made using UPI.");
    }

}
