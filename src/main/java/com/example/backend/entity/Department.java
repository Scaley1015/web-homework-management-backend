package com.example.backend.entity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "department")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, name = "department_name")
    private String name;

    @Column(name = "last_update_time")
    private String time; // 最后操作时间

    public Department() {}

    public Department(String mName, String mTime) {
        name = mName;
        time = mTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long mId) {
        id = mId;
    }

    public String getName() {
        return name;
    }

    public void setName(String mName) {
        name = mName;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String mTime) {
        time = mTime;
    }

    @Override
    public String toString() {
        return "Department [id=" + id + ", name=" + name + ", time=" + time + "]";
    }

    @PrePersist
    @PreUpdate
    public void setLastOperationTime() {
        // 自动设置最后操作时间为当前日期时间
        this.time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}