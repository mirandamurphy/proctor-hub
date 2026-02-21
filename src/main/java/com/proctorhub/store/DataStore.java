package com.proctorhub.store;

import com.proctorhub.model.Booking;
import com.proctorhub.model.Exam;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class DataStore {
    // MVP “fake DB” (in-memory). Static => shared across requests.
    private static final List<Exam> EXAMS = new ArrayList<>();
    private static final List<Booking> BOOKINGS = new ArrayList<>();
    private static final AtomicInteger BOOKING_SEQ = new AtomicInteger(1000);

    static {
        EXAMS.add(new Exam(1, "CST101", "Intro to Programming", "2026-04-10", "10:00", "A201", 30));
        EXAMS.add(new Exam(2, "CST202", "Databases I",          "2026-04-12", "13:00", "B105", 25));
        EXAMS.add(new Exam(3, "CST303", "Web Development",      "2026-04-15", "09:00", "C310", 20));
    }

    public static List<Exam> getExams() {
        return Collections.unmodifiableList(EXAMS);
    }

    public static Exam findExamById(int id) {
        for (Exam e : EXAMS) {
            if (e.getId() == id) return e;
        }
        return null;
    }

    public static List<Booking> getBookingsForStudent(String studentId) {
        List<Booking> out = new ArrayList<>();
        for (Booking b : BOOKINGS) {
            if (b.getStudentId().equals(studentId)) out.add(b);
        }
        return out;
    }

    public static boolean hasBooking(String studentId, int examId) {
        for (Booking b : BOOKINGS) {
            if (b.getStudentId().equals(studentId) && b.getExamId() == examId) return true;
        }
        return false;
    }

    // Returns null on success; otherwise returns an error message
    public static synchronized String book(String studentId, int examId) {
        if (studentId == null || studentId.trim().isEmpty()) return "Student ID is required.";

        Exam exam = findExamById(examId);
        if (exam == null) return "Exam not found.";

        String sid = studentId.trim();

        if (hasBooking(sid, examId)) return "You already booked this exam.";
        if (exam.getSeatsLeft() <= 0) return "No seats left for this exam.";

        exam.decrementSeat();
        BOOKINGS.add(new Booking(BOOKING_SEQ.incrementAndGet(), sid, examId));
        return null;
    }

    // Returns null on success; otherwise returns an error message
    public static synchronized String cancel(String studentId, int bookingId) {
        if (studentId == null || studentId.trim().isEmpty()) return "Student ID is required.";

        String sid = studentId.trim();

        Booking target = null;
        for (Booking b : BOOKINGS) {
            if (b.getBookingId() == bookingId && b.getStudentId().equals(sid)) {
                target = b;
                break;
            }
        }
        if (target == null) return "Booking not found.";

        Exam exam = findExamById(target.getExamId());
        if (exam != null) exam.incrementSeat();

        BOOKINGS.remove(target);
        return null;
    }
}
