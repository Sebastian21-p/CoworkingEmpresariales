package com.example.notificationservice.controller;

import com.example.notificationservice.dto.NotificationRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @PostMapping
    public ResponseEntity<Map<String, Object>> sendNotification(@RequestBody NotificationRequestDto request) {

        System.out.println("========================================");
        System.out.println("  NOTIFICACIÓN RECIBIDA");
        System.out.println("========================================");
        System.out.println("  Para: " + request.getPersonName());
        System.out.println("  Documento: " + request.getPersonDocument());
        System.out.println("  Email: " + request.getPersonEmail());
        System.out.println("  Sede: " + request.getBranchName());
        System.out.println("  Mensaje: " + request.getMessage());
        System.out.println("  Fecha: " + LocalDateTime.now());
        System.out.println("========================================");

        return ResponseEntity.ok(Map.of(
                "status", "SENT",
                "message", "Notificación enviada exitosamente",
                "timestamp", LocalDateTime.now().toString()
        ));
    }
}
