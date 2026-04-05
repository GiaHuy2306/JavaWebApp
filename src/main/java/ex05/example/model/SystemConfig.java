package ex05.example.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SystemConfig {

    // Tiêm giá trị mặc định trực tiếp vào biến
    @Value("Cyber Center - Cơ sở Cầu Giấy")
    private String branchName;

    @Value("08:00 AM - 11:00 PM")
    private String openingHour;

    public void printConfigInfo() {
        System.out.println("=== THÔNG TIN HỆ THỐNG ===");
        System.out.println("Tên chi nhánh : " + branchName);
        System.out.println("Giờ mở cửa   : " + openingHour);
        System.out.println("==========================");
    }
}