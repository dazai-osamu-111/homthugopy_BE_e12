package com.example.HTGY.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HTGY.entity.Feedback;
import com.example.HTGY.repository.FeedbackRepository;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository repository;

    public Feedback createFeedback(Feedback feedback) {
        // Tạo mã tra cứu ngắn gọn
        String code = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        feedback.setTrackingCode(code);
        return repository.save(feedback);
    }

    public Optional<Feedback> getByTrackingCode(String code) {
        return repository.findByTrackingCode(code);
    }

    // NGHIỆP VỤ CHO ADMIN
    public List<Feedback> getAllFeedbacks() {
        return repository.findAllByOrderByCreatedAtDesc();
    }

    public Feedback respondToFeedback(Long id, String adminResponse) {
        Feedback feedback = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn thư với ID: " + id));
        
        feedback.setAdminResponse(adminResponse);
        feedback.setStatus("PROCESSED"); // Chuyển trạng thái sau khi phản hồi
        
        return repository.save(feedback);
    }
}