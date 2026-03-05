package com.proctorhub.user;

import java.util.List;

import com.proctorhub.beans.User;
import com.proctorhub.exceptions.InvalidCredentialsException;
import com.proctorhub.model.Accommodation;
import com.proctorhub.model.Booking;
import com.proctorhub.store.DataStore;

/**
 * Students can book exams and view accommodations on their profile
 */
public class Student extends User implements PersonalAccommodationViewer {

    public Student() {
        super();
    }

    public Student(String username, String password, String firstName, String lastName, String email) {
        super(username, password, firstName, lastName, email);
    }

    /**
     * attempt to book an exam for this student. returns null on success or an
     * error message.
     */
    public String bookExam(int examId) {
        return DataStore.book(getUsername(), examId);
    }

    /**
     * return all bookings associated with this student.
     */
    public List<Booking> getBookings() {
        return DataStore.getBookingsForStudent(getUsername());
    }

    /**
     * view accommodations associated with this student.
     */
    public void view() {
        // not really used; kept for compatibility
        DataStore.getAccommodationsForStudent(getUsername());
    }

    public List<Accommodation> getAccommodations() {
        return DataStore.getAccommodationsForStudent(getUsername());
    }

    public void login(String enteredPassword) throws InvalidCredentialsException {
        super.login(enteredPassword);
    }
}
//

