package com.seiberea.demoseibereanotificationservicev2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;


@SpringBootApplication
public class DemoseibereaNotificationServiceV2Application {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(DemoseibereaNotificationServiceV2Application.class, args);
        NotificationManager manager = context.getBean(NotificationManager.class);
        manager.sendNotification("Hello, this is a test message!");
    }
}