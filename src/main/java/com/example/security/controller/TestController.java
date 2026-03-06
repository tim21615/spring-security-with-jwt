package com.example.security.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@CrossOrigin(value = "http://localhost:4200")
@RestController
public class TestController {

    @GetMapping("/test/delay")
    public ResponseEntity<Map<String, Object>> delayResponse() {
        try {
            // 等待 2 秒
            Thread.sleep(2000);

            // 準備成功響應
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "操作成功");
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.ok(response);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            // 如果被中斷，返回錯誤響應
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "操作被中斷");

            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }
}
