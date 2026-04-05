package com.cybercenter;

import com.cybercenter.config.AppConfig;
import com.cybercenter.service.PlaySessionService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/*
* Phần 1: Phân tích & Thiết kế (README)
1. Định nghĩa Input / Output

Input:

username (String): Tên tài khoản hoặc mã hội viên của khách hàng.

balance (double): Số dư hiện tại của tài khoản (VNĐ).

Output:

Trường hợp hợp lệ và đủ tiền (balance >= 5000): Không có cảnh báo, chỉ log giao dịch bình thường.

Trường hợp hợp lệ nhưng sắp hết tiền (0 <= balance < 5000): Log cảnh báo được phát ra (Âm thanh cho phòng thường, hoặc Popup cho phòng VIP).

Trường hợp bẫy dữ liệu (username rỗng/null hoặc balance < 0): Log thông báo lỗi đồng bộ hoặc dữ liệu không hợp lệ, không ném Exception làm sập hệ thống.

2. Đề xuất kỹ thuật DI (Dependency Injection)

Kỹ thuật sử dụng: Constructor Injection.

Lý do chọn: Đảm bảo tính bất biến (immutability) cho phụ thuộc (sử dụng từ khóa final). Quan trọng hơn, nếu Spring Container
không tìm thấy Bean WarningService, quá trình khởi tạo ứng dụng sẽ thất bại ngay lập tức (Fail-fast), tránh lỗi NullPointerException
tiềm ẩn ở thời điểm chạy (Runtime).
* */

public class MainApp {
    public static void main(String[] args) {
        // 1. Khởi tạo IoC Container
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // 2. Lấy Bean từ Container (Không dùng từ khóa 'new')
        PlaySessionService sessionService = context.getBean(PlaySessionService.class);

        System.out.println("=== KIỂM TRA LUỒNG BÌNH THƯỜNG ===");
        sessionService.checkSession("game_thu_01", 15000); // Đủ tiền
        sessionService.checkSession("game_thu_02", 4500);  // Sắp hết tiền (Dưới 5000)

        System.out.println("\n=== KIỂM TRA BẪY DỮ LIỆU (KHÔNG CRASH) ===");
        sessionService.checkSession("", 10000);            // Lỗi Username rỗng
        sessionService.checkSession(null, 2000);           // Lỗi Username null
        sessionService.checkSession("hacker_99", -500);    // Lỗi số dư âm
    }
}
