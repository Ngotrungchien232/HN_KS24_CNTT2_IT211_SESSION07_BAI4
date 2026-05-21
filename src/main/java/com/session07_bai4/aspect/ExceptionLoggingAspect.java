package com.session07_bai4.aspect;


import com.session07_bai4.exception.ResourceNotFoundException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

// Ghi log bi mat o tang Service
// Client KHONG biet gi ve log nay
@Aspect
@Component
public class ExceptionLoggingAspect {

    // Bat exception o tat ca method trong tang Service
    @AfterThrowing(
            pointcut = "execution(* com.example.elearning.service.*.*(..))",
            throwing = "ex"
    )
    public void logServiceException(JoinPoint joinPoint, Exception ex) {

        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();

        // Ghi log chi tiet noi bo - trong thuc te se ghi ra file
        System.out.println("=== AUDIT LOG (NOI BO) ===");
        System.out.println("Thoi gian  : " + LocalDateTime.now());
        System.out.println("Lop        : " + className);
        System.out.println("Phuong thuc: " + methodName);
        System.out.println("Loai loi   : " + ex.getClass().getSimpleName());
        System.out.println("Chi tiet   : " + ex.getMessage());

        // In tham so truyen vao method bi loi
        Object[] args = joinPoint.getArgs();
        if (args != null && args.length > 0) {
            System.out.println("Tham so    : ");
            for (int i = 0; i < args.length; i++) {
                System.out.println("  [" + i + "] = " + args[i]);
            }
        }

        System.out.println("=== KET THUC LOG ===");
        // Exception VAN duoc nem tiep len Controller
        // @AfterThrowing khong the chay duoc luong
    }

    // Bat rieng ResourceNotFoundException de log chi tiet hon
    @AfterThrowing(
            pointcut = "execution(* com.example.elearning.service.*.*(..))",
            throwing = "ex"
    )
    public void logResourceNotFound(JoinPoint joinPoint,
                                    ResourceNotFoundException ex) {

        System.out.println("=== CANH BAO TAI NGUYEN ===");
        System.out.println("Tai nguyen : " + ex.getResourceName());
        System.out.println("Id bi mat  : " + ex.getResourceId());
        System.out.println("=== HET CANH BAO ===");
    }
}