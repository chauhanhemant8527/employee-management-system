package com.employee.controller;


import com.employee.entities.Notification;
import com.employee.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin("*")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping
    public Notification send(@RequestBody Notification n) {
        return service.save(n);
    }

    @GetMapping
    public List<Notification> all() {
        return service.getAll();
    }
}