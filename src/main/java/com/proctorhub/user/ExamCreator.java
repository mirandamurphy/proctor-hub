package com.proctorhub.user;

import com.proctorhub.model.Exam;

/**
 * Allows a user to create exams
 */
public interface ExamCreator {

    default void create(Exam exam){
        //create exam
    }
}
