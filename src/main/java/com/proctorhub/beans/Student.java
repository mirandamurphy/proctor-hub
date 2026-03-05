//package com.proctorhub.beans;
//
//import java.util.List;
//
//import com.proctorhub.exceptions.InvalidCredentialsException;
//import com.proctorhub.model.Accommodation;
//import com.proctorhub.model.Booking;
//import com.proctorhub.store.DataStore;
//
///**
// * Students can book exams and view accommodations on their profile
// */
//public class Student extends User implements PersonalAccommodationViewer {
//
//    private Profile profile = new Profile();
//
//    public Profile getProfile() {
//        return profile;
//    }
//
//    String firstName = profile.getFirstName();
//    String lastName = profile.getLastName();
//
//
//    public Student() {
//        super();
//    }
//
//
//    public Student(String email, String password) {
//        super(email, password);
//    }
//
//
//
//
//
//    /**
//     * attempt to book an exam for this student. returns null on success or an
//     * error message.
//     */
//    public String bookExam(int examId) {
//        return DataStore.book(getUsername(), examId);
//    }
//
//    /**
//     * return all bookings associated with this student.
//     */
//    public <Booking> List<Booking> getBookings() {
//        return (List<Booking>) DataStore.getBookingsForStudent(getUsername());
//    }
//
//    /**
//     * view accommodations associated with this student.
//     */
//    public void view() {
//        // not really used; kept for compatibility
//        DataStore.getAccommodationsForStudent(getUsername());
//    }
//
//    public <Accommodation> List<Accommodation> getAccommodations() {
//        return (List<Accommodation>) DataStore.getAccommodationsForStudent(getUsername());
//    }
//
//    public String getUsername() {
//        return
//    }
//
//    public void login(String enteredPassword) throws InvalidCredentialsException {
//        super.login(enteredPassword);
//    }
//}
//

