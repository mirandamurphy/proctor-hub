package com.proctorhub.dao;

import com.proctorhub.model.Exam;
import com.proctorhub.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class ExamDao {

    public static void addExam(Exam exam) throws SQLException {
        try{
            Connection connection = DBConnection.getConnectionToDatabase();

            // SQL QUERY
            final String CREATE_EXAM_QUERY = ("INSERT INTO EXAM (title, exam_format, duration, due_date) VALUES (?,?,?,?)");
            // PreparedStatement with option to get auto-generated keys
            PreparedStatement statement = connection.prepareStatement(CREATE_EXAM_QUERY, Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, exam.getTitle());
            statement.setString(2, exam.get);
    }
}
