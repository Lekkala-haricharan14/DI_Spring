package comp;

import annotation.MySpringConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "comp")

public class Mainn {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(Mainn.class);
        PaymentManager pm = context.getBean(PaymentManager.class);
//        Payment p=(Upi)context.getBean(Upi.class);
//        pm.setPayment(p);
        pm.payRecharge(5000);

    }
}
