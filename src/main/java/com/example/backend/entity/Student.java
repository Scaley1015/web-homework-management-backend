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
@Table(name = "student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, name = "student_name")
    private String name;
    @Column(nullable = false)
    private String gender;

    @Column(nullable = false, name = "student_id")
    private String studentId;
    @Column(nullable = false)
    private String className;

    @Column(nullable = false, name = "phone_number")
    private String phoneNumber;
    @Column(name = "school_level")
    private String level;
    
    @Column(name = "punish_times")
    private int punishTimes;
    @Column(name = "punish_points")
    private int punishPoints;

    @Column(name = "last_update_time")
    private String time; // 最后操作时间

    public Student() {}

    public Student(String mName, String mGender, String mStudentId, String mClassName, String mPhoneNumber, String mLevel, int mPunishTimes, int mPunishPoints) {
        name = mName;
        gender = mGender;

        studentId = mStudentId;
        className = mClassName;

        phoneNumber = mPhoneNumber;
        level = mLevel;

        punishTimes = mPunishTimes;
        punishPoints = mPunishPoints;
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

    public String getGender() {
        return gender;
    }

    public void setGender(String mGender) {
        gender = mGender;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String mStudentId) {
        studentId = mStudentId;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String mClassName) {
        className = mClassName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String mPhoneNumber) {
        phoneNumber = mPhoneNumber;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String mLevel) {
        level = mLevel;
    }

    public int getPunishTimes() {
        return punishTimes;
    }

    public void setPunishTimes(int mPunishTimes) {
        punishTimes = mPunishTimes;
    }

    public int getPunishPoints() {
        return punishPoints;
    }

    public void setPunishPoints(int mPunishPoints) {
        punishPoints = mPunishPoints;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String mTime) {
        time = mTime;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", gender=" + gender + ", student_id=" + studentId
                + ", class_name=" + className + ", phone_number=" + phoneNumber + ", level=" + level
                + ", punish_times=" + punishTimes + ", punish_points=" + punishPoints + ", time=" + time + "]";
    }

    @PrePersist
    @PreUpdate
    public void setLastOperationTime() {
        // 自动设置最后操作时间为当前日期时间
        this.time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}