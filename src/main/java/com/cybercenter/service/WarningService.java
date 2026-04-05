package com.cybercenter.service;


// Interface chung cho mọi loại cảnh báo
public interface WarningService {
    void sendWarning(String username, double currentBalance);
}