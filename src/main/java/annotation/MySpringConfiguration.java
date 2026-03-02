package annotation;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

public class MySpringConfiguration {
//    @Bean
//    public String getMessage() {
//        return "Hello, Spring!";
//    }
//
//    @Bean
//    public String getAnotherMessage() {
//        return "Welcome to Spring Framework!";
//    }
//
//    @Bean
//    public HelloService getHelloService(String getMessage) {
//        return new HelloService(getMessage);
//    }

    @Bean
    public Notification getEmail() {
        return new Email();
    }

    @Bean
    @Primary
    public Notification getWhatsappNotification() {
        return new WhatsappNotification();
    }

    @Bean
    public NotificationManager getNotificationManager(@Qualifier("getEmail") Notification notification) {
       NotificationManager manager=new NotificationManager();
       return manager;
    }

}
