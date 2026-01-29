package com.employee.service;

import com.employee.entities.Notification;

import java.util.List;

public interface NotificationService {

    Notification save(Notification n);

    List<Notification> getAll();
}

