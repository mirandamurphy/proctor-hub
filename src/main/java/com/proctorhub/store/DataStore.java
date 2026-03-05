package com.proctorhub.store;

import com.proctorhub.beans.Accommodation;
import com.proctorhub.beans.Booking;
import com.proctorhub.beans.Exam;
//import com.proctorhub.beans.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;



public class DataStore {

    // MVP “fake DB” (in-memory). Static => shared across requests.
    private static final List<Exam> EXAMS = new ArrayList<>();
    private static final List<Booking> BOOKINGS = new ArrayList<>();
    private static final AtomicInteger BOOKING_SEQ = new AtomicInteger(1000);

    static {
        EXAMS.add(new Exam(1, "CST101", "Intro to Programming", "2026-04-10", "10:00", "A201", 30));
        EXAMS.add(new Exam(2, "CST202", "Databases I", "2026-04-12", "13:00", "B105", 25));
        EXAMS.add(new Exam(3, "CST303", "Web Development", "2026-04-15", "09:00", "C310", 20));
    }

    public static List<Exam> getExams() {
        return Collections.unmodifiableList(EXAMS);
    }

    public static Exam findExamById(int id) {
        for (Exam e : EXAMS) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    public static List<Booking> getBookingsForStudent(String studentId) {
        List<Booking> out = new ArrayList<>();
        for (Booking b : BOOKINGS) {
            if (b.getStudentId().equals(studentId)) {
                out.add(b);
            }
        }
        return out;
    }

    public static boolean hasBooking(String studentId, int examId) {
        for (Booking b : BOOKINGS) {
            if (b.getStudentId().equals(studentId) && b.getExamId() == examId) {
                return true;
            }
        }
        return false;
    }

    // Returns null on success; otherwise returns an error message
    public static synchronized String book(String studentId, int examId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return "Student ID is required.";
        }

        Exam exam = findExamById(examId);
        if (exam == null) {
            return "Exam not found.";
        }

        String sid = studentId.trim();

        if (hasBooking(sid, examId)) {
            return "You already booked this exam.";
        }
        if (exam.getSeatsLeft() <= 0) {
            return "No seats left for this exam.";
        }

        exam.decrementSeat();
        BOOKINGS.add(new Booking(BOOKING_SEQ.incrementAndGet(), sid, examId));
        return null;
    }

    // Returns null on success; otherwise returns an error message
    public static synchronized String cancel(String studentId, int bookingId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return "Student ID is required.";
        }

        String sid = studentId.trim();

        Booking target = null;
        for (Booking b : BOOKINGS) {
            if (b.getBookingId() == bookingId && b.getStudentId().equals(sid)) {
                target = b;
                break;
            }
        }
        if (target == null) {
            return "Booking not found.";
        }

        Exam exam = findExamById(target.getExamId());
        if (exam != null) {
            exam.incrementSeat();
        }

        BOOKINGS.remove(target);
        return null;
    }

    // ---------- USER MANAGEMENT (very simple in-memory) -----------
    private static final Map<String, String> USERS = new HashMap<>();                // username -> password
    private static final Map<String, String> RESET_TOKENS = new HashMap<>();         // token -> username

    public static synchronized String registerUser(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            return "Username required.";
        }
        if (password == null || password.isEmpty()) {
            return "Password required.";
        }
        String u = username.trim();
        if (USERS.containsKey(u)) {
            return "Username already taken.";
        }
        USERS.put(u, password);
        return null;
    }

//    public static synchronized String registerUser(Student student) {
//        return registerUser(student.getUsername(), student.getPassword());
//    }

    public static boolean validateLogin(String username, String password) {
        if (username == null || password == null) {
            return false;
        }
        String u = username.trim();
        String stored = USERS.get(u);
        return stored != null && stored.equals(password);
    }

    public static boolean userExists(String username) {
        if (username == null) {
            return false;
        }
        return USERS.containsKey(username.trim());
    }

    public static synchronized String generateResetToken(String username) {
        if (username == null) {
            return null;
        }
        String u = username.trim();
        if (!USERS.containsKey(u)) {
            return null;
        }
        String token = UUID.randomUUID().toString();
        RESET_TOKENS.put(token, u);
        return token;
    }

    public static String validateResetToken(String token) {
        if (token == null) {
            return null;
        }
        return RESET_TOKENS.get(token);
    }

    public static synchronized String resetPassword(String token, String newPassword) {
        String u = validateResetToken(token);
        if (u == null) {
            return "Invalid or expired token.";
        }
        if (newPassword == null || newPassword.isEmpty()) {
            return "Password required.";
        }
        USERS.put(u, newPassword);
        RESET_TOKENS.remove(token);
        return null;
    }

    /**
     * Change the password for a logged-in user. Returns null on success or an
     * error message.
     */
    public static synchronized String changePassword(String username, String oldPassword, String newPassword) {
        if (username == null || oldPassword == null || newPassword == null) {
            return "All fields are required.";
        }
        String u = username.trim();
        String stored = USERS.get(u);
        if (stored == null) {
            return "User not found.";
        }
        if (!stored.equals(oldPassword)) {
            return "Old password is incorrect.";
        }
        if (newPassword.isEmpty()) {
            return "New password cannot be empty.";
        }
        USERS.put(u, newPassword);
        return null;
    }

    public static List<Accommodation> getAccommodationsForStudent(String username) {
        // TODO: Implement accommodation storage and retrieval
        return new ArrayList<>();
    }
}
