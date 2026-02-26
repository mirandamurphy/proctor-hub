package com.proctorhub.model;

public class Exam {
    private final int id;
    private final String courseCode;
    private final String title;
    private final String date;   // MVP: store as String
    private final String time;
    private final String room;
    private int seatsLeft;

    public Exam(int id, String courseCode, String title, String date, String time, String room, int seatsLeft) {
        this.id = id;
        this.courseCode = courseCode;
        this.title = title;



        this.date = date;
        this.time = time;
        this.room = room;
        this.seatsLeft = seatsLeft;
    }

    public int getId() { return id; }
    public String getCourseCode() { return courseCode; }
    public String getTitle() { return title; }

    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getRoom() { return room; }
    public int getSeatsLeft() { return seatsLeft;}


    public void decrementSeat() { seatsLeft--; }
    public void incrementSeat() { seatsLeft++; }
}
