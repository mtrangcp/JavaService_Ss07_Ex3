package com.btvn.ss7ex3.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {
    private boolean verifyOtp(String otp) {
        return "123".equals(otp);
    }

    @Around("@annotation(com.btvn.ss7ex3.annotation.RequiresOTP)")
    public Object checkOTP(ProceedingJoinPoint joinPoint) throws Throwable {

        Object[] args = joinPoint.getArgs();
        String otpInput = null;

        for (Object arg : args) {
            if (arg instanceof String) {
                otpInput = (String) arg;
            }
        }

        if (otpInput == null || otpInput.trim().isEmpty()) {
            throw new IllegalArgumentException("Giao dịch bị từ chối: Mã OTP không được để trống!");
        }

        if (!verifyOtp(otpInput)) {
            throw new RuntimeException("Giao dịch thất bại: Sai mã OTP!");
        }

        return joinPoint.proceed();
    }
}
