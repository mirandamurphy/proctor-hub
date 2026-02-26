package com.proctorhub.model;

public class Booking {
    private final int bookingId;
    private final String studentId;
    private final int examId;

    public Booking(int bookingId, String studentId, int examId) {
        this.bookingId = bookingId;
        this.studentId = studentId;
        this.examId = examId;
    }

    public int getBookingId() { return bookingId; }
    public String getStudentId() { return studentId; }
    public int getExamId() { return examId; }
}
