package com.Receipt;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateID {
    private String day;
    private String month;
    private String year;
    private String time;

    // Constructor automatically sets current date and time
    public DateID() {
        LocalDateTime now = LocalDateTime.now();
        this.day = String.format("%02d", now.getDayOfMonth());
        this.month = String.format("%02d", now.getMonthValue());
        this.year = String.valueOf(now.getYear());
        this.time = now.format(DateTimeFormatter.ofPattern("hh:mm a"));
    }

    // Getters
    public String getOrderDay() {

        return day;
    }
    public String getOrderMonth() {

        return month;
    }
    public String getOrderYear() {

        return year;
    }
    public String getTime() {

        return time;
    }
    public String getFullDate() {

        return day + "-" + month + "-" + year;
    }
}


