package com.example.domacenaloge;

public class Homework {

    public String title;
    public String subject;
    public String description;
    public String priority;
    public int day;
    public int month;
    public int year;
    public boolean done = false;

    public Homework(String title, String subject, String description, String priority,
                    int day, int month, int year) {
        this.title = title;
        this.subject = subject;
        this.description = description;
        this.priority = priority;
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public String getDate() {
        return day + "." + (month + 1) + "." + year;
    }
}
