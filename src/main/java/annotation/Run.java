package annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class Run {
    public static void main(String[] args) {

        NotificationManager nm=null;
        Scanner sc=new Scanner(System.in);
        int op;
        nm=(NotificationManager) context.getBean("getNotificationManager");

        System.out.println("Enter 1 for Email and 2 for Whatsapp Notification");
        op=sc.nextInt();
        switch(op){
            case 1:
                nm.setNotification((Email) context.getBean("getEmail"));
                break;
            case 2:
                nm.setNotification((WhatsappNotification) context.getBean("getWhatsappNotification"));
                break;
        }

        //NotificationManager nm=(NotificationManager) context.getBean("getNotificationManager");
        nm.sendNotification("Hello, Spring Framework!");
    }
}
