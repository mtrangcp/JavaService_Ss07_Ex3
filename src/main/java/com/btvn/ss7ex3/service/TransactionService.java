package com.btvn.ss7ex3.service;

import com.btvn.ss7ex3.annotation.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Rút tiền thành công: " + amount;
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        return "Chuyển khoản thành công đến " + toUser + " số tiền " + amount;
    }

    public String getBalance() {
        return "Số dư hiện tại của bạn là: 50,000,000 VND";
    }
}
