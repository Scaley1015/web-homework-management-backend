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
@Table(name = "class_name")
public class ClassName {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "school_class_name")
    private String name;
    @Column(name = "class_location")
    private String location;
    
    @Column(nullable = false, name = "begin_date")
    private String beginDate; // 开课时间
    @Column(nullable = false, name = "end_date")
    private String endDate; // 结课时间

    @Column(nullable = false, name = "head_teacher")
    private String headTeacher;

    @Column(name = "last_update_time")
    private String time; // 最后操作时间

    public ClassName() {}

    public ClassName(String mName, String mLocation, String mBeginDate, String mEndDate, String mHeadTeacher, String mTime) {
        name = mName;
        location = mLocation;

        beginDate = mBeginDate;
        endDate = mEndDate;

        headTeacher = mHeadTeacher;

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

    public String getLocation() {
        return location;
    }

    public void setLocation(String mLocation) {
        location = mLocation;
    }

    public String getBeginDate() {
        return beginDate;
    }

    public void setBeginDate(String mBeginDate) {
        beginDate = mBeginDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String mEndDate) {
        endDate = mEndDate;
    }

    public String getHeadTeacher() {
        return headTeacher;
    }

    public void setHeadTeacher(String mHeadTeacher) {
        headTeacher = mHeadTeacher;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String mTime) {
        time = mTime;
    }

    @Override
    public String toString() {
        return "ClassName [id=" + id + ", name=" + name + ", location=" + location + ", beginDate=" + beginDate
                + ", endDate=" + endDate + ", headTeacher=" + headTeacher + ", time=" + time + "]";
    }

    @PrePersist
    @PreUpdate
    public void setLastOperationTime() {
        // 自动设置最后操作时间为当前日期时间
        this.time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}