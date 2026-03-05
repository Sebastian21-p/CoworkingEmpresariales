package com.example.coworkingsempresariales.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class NotificationClient {

    @Value("${notification.service.url}")
    private String notificationServiceUrl;

    private final RestTemplate restTemplate;

    public NotificationClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void sendCouponNotification(String personName, String personDocument,
                                        String personEmail, String branchName) {
        try {
            Map<String, String> request = Map.of(
                    "personName", personName,
                    "personDocument", personDocument,
                    "personEmail", personEmail,
                    "branchName", branchName,
                    "message", "¡Felicidades! Has acumulado mas de 20 horas en " + branchName
                             + " y se te ha generado un cupon de fidelidad valido por 10 dias."
            );

            restTemplate.postForEntity(notificationServiceUrl, request, String.class);
            System.out.println("Notificación enviada exitosamente para: " + personName);

        } catch (Exception e) {
            System.out.println("No se pudo enviar la notificación: " + e.getMessage());
        }
    }
}
