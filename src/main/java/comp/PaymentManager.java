package comp;

import org.springframework.stereotype.Component;

@Component
public class PaymentManager {
    private Payment payment;
    public PaymentManager(Payment payment) {
        this.payment = payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public void payRecharge(double amount) {
        System.out.println("Paying recharge of " + amount);
        payment.makePayment(amount);
    }

    public void payBill(double amount) {
        System.out.println("Paying bill of " + amount);
        payment.makePayment(amount);
    }


}
