package com.example.HTGY.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.HTGY.entity.Feedback;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    Optional<Feedback> findByTrackingCode(String trackingCode);

    // Lấy tất cả và sắp xếp theo ngày tạo giảm dần (dành cho Admin)
    List<Feedback> findAllByOrderByCreatedAtDesc();
}