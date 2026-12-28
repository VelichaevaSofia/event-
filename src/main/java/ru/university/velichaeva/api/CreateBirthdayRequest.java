package ru.university.velichaeva.api;

import java.time.LocalDate;
import java.time.LocalTime;

public class CreateBirthdayRequest {

    private String name;
    private LocalDate date;
    private LocalTime hourBirth;
    private String gift;
    private String description;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getHourBirth() {
        return hourBirth;
    }

    public void setHourBirth(LocalTime hourBirth) {
        this.hourBirth = hourBirth;
    }

    public String getGift() {
        return gift;
    }

    public void setGift(String gift) {
        this.gift = gift;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}