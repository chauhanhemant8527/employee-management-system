package com.employee.repository;

import com.employee.entities.Employee;
import com.employee.entities.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

}