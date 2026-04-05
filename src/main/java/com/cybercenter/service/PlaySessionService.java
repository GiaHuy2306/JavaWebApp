package com.cybercenter.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class PlaySessionService {

    private final WarningService warningService;

    // Sử dụng Constructor Injection
    // @Qualifier dùng để chỉ định chính xác loại cảnh báo muốn dùng.
    // Nếu muốn đổi sang VIP, chỉ cần đổi "audioWarning" thành "popupWarning".
    @Autowired
    public PlaySessionService(@Qualifier("audioWarning") WarningService warningService) {
        this.warningService = warningService;
    }

    public void checkSession(String username, double balance) {
        // --- XỬ LÝ BẪY DỮ LIỆU ---
        if (username == null || username.trim().isEmpty()) {
            System.err.println("[LỖI DỮ LIỆU] Username không hợp lệ. Từ chối xử lý cảnh báo.");
            return; // Thoát an toàn
        }

        if (balance < 0) {
            System.err.println("[LỖI ĐỒNG BỘ] Số dư của " + username + " đang âm (" + balance + "). Cần kiểm tra lại Database!");
            return;
        }
        // -------------------------

        // --- LOGIC NGHIỆP VỤ CHÍNH ---
        if (balance < 5000) {
            warningService.sendWarning(username, balance);
        } else {
            System.out.println("[INFO] Tài khoản " + username + " đang chơi ổn định. Số dư: " + balance);
        }
    }
}