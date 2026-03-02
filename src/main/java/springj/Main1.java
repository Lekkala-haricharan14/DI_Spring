package springj;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationconfig.xml");
//        Object obj= context.getBean("helloBean");
//        HelloService service=(HelloService) obj;
        //HelloService service = context.getBean("helloBean", HelloService.class);
       // service.sayHello();
        int op;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 1 for UPI, 2 for Debit Card and 3 for Credit Card");
        op=sc.nextInt();
        ExpenseTracker exp=(ExpenseTracker) context.getBean("exp");
        PaymentService ps=null;
        switch(op){
            case 1:
                 ps=(PaymentService) context.getBean("upi");

                break;
            case 2:
                ps=(PaymentService) context.getBean("debit");

                break;
            case 3:
                ps=(PaymentService) context.getBean("credit");

                break;
        }
        exp.setPaymentService(ps);
        exp.payRent(5000);
        exp.payRecharge(300);


    }
}
