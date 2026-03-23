package com.proctorhub.dao;

import com.proctorhub.beans.Exam;
import com.proctorhub.beans.ExamBean;
import com.proctorhub.util.DBConnection;

import java.sql.*;

/**
 * This will be in MVP 2.0
 *
 */

//public class ExamDao {
//
//    public static void addExam(Exam exam) {
//        try{
//            Connection connection = DBConnection.getConnectionToDatabase();
//
//            // SQL QUERY
//            final String CREATE_EXAM_QUERY = ("INSERT INTO EXAM (title, exam_format, duration, due_date) VALUES (?,?,?,?)");
//            // PreparedStatement with option to get auto-generated keys
//            PreparedStatement statement = connection.prepareStatement(CREATE_EXAM_QUERY, Statement.RETURN_GENERATED_KEYS);
//            statement.setString(1, exam.getTitle());
//            statement.setString(2, exam.getFormat());
//            statement.setString(3, exam.getDuration());
//            statement.setTimestamp(4, exam.getDueDate());
//
//            statement.executeQuery();
//
//            // Get auto-generated keys
//            ResultSet resultSet = statement.getGeneratedKeys();
//
//            // get exam PK from Exam table
//            if(resultSet.next()){
//                exam.setExamId(resultSet.getInt(1));
//                resultSet.close();
//                statement.close();
//            }
//
//            } catch (ClassNotFoundException exception) {
//            exception.printStackTrace();
//        } catch (SQLException exception){
//            exception.printStackTrace();
//        }
//    }
//}
