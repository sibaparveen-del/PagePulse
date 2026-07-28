package com.pagepulse.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.pagepulse.model.AuditResponse;

public class AuditServiceTest {

    AuditService auditService = new AuditService();

    @Test
    void testValidWebsite() {
        AuditResponse response = auditService.auditWebsite("https://example.com");

        assertEquals(200, response.getStatus());
        assertNotNull(response.getTitle());
        assertTrue(response.getResponseTime() > 0);
    }

    @Test
    void testInvalidWebsite() {
        AuditResponse response = auditService.auditWebsite("https://invalidwebsite123456.com");

        assertEquals(500, response.getStatus());
    }

    @Test
    void testEmptyURL() {
        AuditResponse response = auditService.auditWebsite("");

        assertEquals(500, response.getStatus());
    }
}