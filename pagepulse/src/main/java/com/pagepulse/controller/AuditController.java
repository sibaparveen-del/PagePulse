package com.pagepulse.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pagepulse.model.AuditResponse;
import com.pagepulse.service.AuditService;

@Controller
public class AuditController {

    @Autowired
    private AuditService auditService;

    @GetMapping("/")
    public String home() {
    	return "index";
    }
    @GetMapping("/api/audit")
    @ResponseBody
    public AuditResponse auditWebsite(@RequestParam String url) {
        return auditService.auditWebsite(url);
    }
}