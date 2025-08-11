package com.example.session05.model.entity;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class Student {
    private int id;
    private String name;
    private String email;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthDay;
    private Float avgMark;

    public Student() {
    }

    public Student(int id, String name,String email, LocalDate birthDay, Float avgMark) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.birthDay = birthDay;
        this.avgMark = avgMark;
    }





    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDay() {
        return birthDay;
    }

    public void setBirthDay(LocalDate birthDay) {
        this.birthDay = birthDay;
    }

    public Float getAvgMark() {
        return avgMark;
    }

    public void setAvgMark(Float avgMark) {
        this.avgMark = avgMark;
    }
}
