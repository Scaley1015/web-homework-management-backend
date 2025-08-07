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
@Table(name = "staff")
public class Staff {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String username;
    @Column(nullable = false, name = "user_password")
    private String password;

    private String avatar; // 头像存储路径
    @Column(nullable = false, name = "true_name")
    private String name;
    @Column(nullable = false)
    private String gender;
    
    private String profession;
    @Column(name = "join_date")
    private String date; // 入职日期
    private String depart;

    @Column(name = "last_update_time")
    private String time; // 最后操作时间

    public Staff() {}

    public Staff(String mUsername, String mAvatar, String mName, String mGender, String mProfession, String mDate, String mDepart, String mTime) {
        username = mUsername;
        password = "123456";

        avatar = mAvatar;
        name = mName;
        gender = mGender;

        profession = mProfession;
        date = mDate;
        depart = mDepart;

        time = mTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long mId) {
        id = mId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String mUsername) {
        username = mUsername;
    }
    
    public String getPassword() {
        return password;
    }

    public void setPassword(String mPassword) {
        password = mPassword;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String mAvatar) {
        avatar = mAvatar;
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

    public String getProfession() {
        return profession;
    }

    public void setProfession(String mProfession) {
        profession = mProfession;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String mDate) {
        date = mDate;
    }

    public String getDepart() {
        return depart;
    }

    public void setDepart(String mDepart) {
        depart = mDepart;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String mTime) {
        time = mTime;
    }

    @Override
    public String toString() {
        return "Staff [id=" + id + ", userName=" + username + ", password=" + password + ", avatarPath=" + avatar
                + ", name=" + name + ", gender=" + gender + ", profession=" + profession + ", joinDate=" + date
                + ", depart=" + depart + ", lastUpdateTime=" + time + "]";
    }

    @PrePersist
    @PreUpdate
    public void setLastOperationTime() {
        // 自动设置最后操作时间为当前日期时间
        this.time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}