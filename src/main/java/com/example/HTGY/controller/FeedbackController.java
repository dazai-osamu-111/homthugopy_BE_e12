package com.example.HTGY.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.HTGY.entity.Feedback;
import com.example.HTGY.service.FeedbackService;

@RestController
@RequestMapping("/feedback")
@CrossOrigin(origins = "http://localhost:3000") // Cho phép Frontend Next.js truy cập

public class FeedbackController {
    
    @Autowired
    private FeedbackService service;

    @PostMapping("/submit")
    public ResponseEntity<?> submit(@RequestBody Feedback feedback) {
        try {
            // Nghiệp vụ: Lưu góp ý và trả về đối tượng đã kèm trackingCode
            Feedback saved = service.createFeedback(feedback);
            return ResponseEntity.ok(saved); 
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Lỗi khi tiếp nhận góp ý: " + e.getMessage());
        }
    }

    @GetMapping("/track/{code}")
    public ResponseEntity<?> track(@PathVariable String code) {
        // Nghiệp vụ: Tìm kiếm góp ý dựa trên mã tra cứu công dân cung cấp
        return service.getByTrackingCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/admin/all")
    public ResponseEntity<List<Feedback>> getAllFeedbacks() {
        return ResponseEntity.ok(service.getAllFeedbacks());
    }

    @PutMapping("/admin/respond/{id}")
    public ResponseEntity<?> respondToFeedback(@PathVariable Long id, @RequestBody String responseText) {
        try {
            Feedback updated = service.respondToFeedback(id, responseText);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Lỗi khi phản hồi: " + e.getMessage());
        }
    }
}