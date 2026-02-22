package com.example.HTGY.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "feedbacks")
@Data // Tự động tạo Getter, Setter, ToString của Lombok
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 10)
    private String trackingCode; // Mã tra cứu (VD: HTGY1234)

    private String category;    // Phân loại (Góp ý, Khiếu nại, Biểu dương...)
    private String title;       // Tiêu đề góp ý
    
    @Column(columnDefinition = "TEXT")
    private String content;     // Nội dung chi tiết của người dân

    private String citizenName; // Tên người gửi
    private String phoneNumber; // Số điện thoại

    private String status;      // Trạng thái: "PENDING" (Chờ), "PROCESSED" (Đã xử lý)

    @Column(columnDefinition = "TEXT")
    private String adminResponse; // Nội dung phản hồi từ cán bộ Admin

    private LocalDateTime createdAt; // Thời điểm gửi đơn

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.status == null) {
            this.status = "PENDING"; // Mặc định là đang chờ xử lý
        }
    }
}