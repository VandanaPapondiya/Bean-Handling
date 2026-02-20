package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String ar[]){
        ApplicationContext context= new ClassPathXmlApplicationContext("ApplicationContext.xml");
         UserNotification u1= (UserNotification) context.getBean("UserNotificationBean1");
         u1.notifyUser("Hello User, you have a new notification from email!");

         UserNotification u2= (UserNotification) context.getBean("UserNotificationBean2");
         u2.notifyUser("Hello User, you have a new notification from sms!");
    }
}
