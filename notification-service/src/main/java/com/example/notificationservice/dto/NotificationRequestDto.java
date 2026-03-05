package com.example.notificationservice.dto;

import lombok.Data;

@Data
public class NotificationRequestDto {

    private String personName;
    private String personDocument;
    private String personEmail;
    private String branchName;
    private String message;
}
