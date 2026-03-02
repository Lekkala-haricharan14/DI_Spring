package springj;

public class ExpenseTracker {
    private PaymentService paymentService;

//    public ExpenseTracker(PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }

    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void payRent(double amount){
        System.out.println("Paying rent of "+amount);
        paymentService.pay(amount);
    }

    public void payRecharge(double amount){
        System.out.println("Paying recharge of "+amount);
        paymentService.pay(amount);
    }
}
