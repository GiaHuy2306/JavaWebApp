package ex05.example;

import ex05.example.config.AppConfig;
import ex05.example.model.SystemConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        System.out.println("Đang khởi tạo Spring Container...");

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("Khởi tạo thành công! Đang lấy Bean...\n");

        SystemConfig config = context.getBean(SystemConfig.class);

        config.printConfigInfo();
    }
}