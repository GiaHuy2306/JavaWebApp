package com.cybercenter.service;

import org.springframework.stereotype.Component;

// Cảnh báo Popup (Dành cho phòng VIP)
@Component("popupWarning")
public class PopupWarningService implements WarningService {
    @Override
    public void sendWarning(String username, double currentBalance) {
        System.out.println("[POPUP MÀN HÌNH] Cảnh báo góc phải: Tài khoản " + username + " sắp hết tiền (Còn " + currentBalance + " VNĐ).");
    }
}