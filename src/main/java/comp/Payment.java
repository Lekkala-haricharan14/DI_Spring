package comp;

import org.springframework.stereotype.Component;

@Component
public interface Payment {
    void makePayment(double amount);
}
