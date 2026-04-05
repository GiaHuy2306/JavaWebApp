package com.cybercenter.service;

import org.springframework.stereotype.Component;

// Cảnh báo âm thanh (Dành cho phòng thường)
@Component("audioWarning")
public class AudioWarningService implements WarningService {
    @Override
    public void sendWarning(String username, double currentBalance) {
        System.out.println("[ÂM THANH] Píp píp! Tài khoản " + username + " sắp hết tiền (Còn " + currentBalance + " VNĐ).");
    }
}