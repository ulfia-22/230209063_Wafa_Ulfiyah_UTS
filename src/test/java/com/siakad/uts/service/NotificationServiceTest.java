package com.siakad.uts.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

/**
 * Unit test untuk NotificationService menggunakan Mockito.
 * Karena NotificationService tidak memiliki implementasi (hanya interface),
 * maka dilakukan pengujian melalui mock object.
 */

public class NotificationServiceTest {
    private NotificationService notificationService;

    @BeforeEach
    void setUp() {
        // Membuat mock untuk NotificationService
        notificationService = Mockito.mock(NotificationService.class);
    }

    @Test
    void testSendEmail() {
        // Arrange
        String email = "student@example.com";
        String subject = "Pengumuman Nilai";
        String message = "Nilai Anda telah dipublikasikan.";

        // Act
        notificationService.sendEmail(email, subject, message);

        // Assert
        verify(notificationService, times(1))
                .sendEmail(email, subject, message);
    }

    @Test
    void testSendSMS() {
        // Arrange
        String phone = "082156770453";
        String message = "Silakan cek portal akademik Anda.";

        // Act
        notificationService.sendSMS(phone, message);

        // Assert
        verify(notificationService, times(1))
                .sendSMS(phone, message);
    }

    @Test
    void testSendMultipleNotifications() {
        // Arrange
        String email = "student@gmail.com";
        String phone = "082156770453";

        // Act
        notificationService.sendEmail(email, "Reminder", "Batas KRS besok!");
        notificationService.sendSMS(phone, "Segera isi KRS Anda!");

        // Assert
        verify(notificationService, times(1))
                .sendEmail(email, "Reminder", "Batas KRS besok!");
        verify(notificationService, times(1))
                .sendSMS(phone, "Segera isi KRS Anda!");
    }
}

