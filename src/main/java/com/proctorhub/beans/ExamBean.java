package com.proctorhub.beans;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.LocalDateTime;

/**
 * Bean to represent Exam Entity
 * @author Miranda
 */
@ManagedBean
public class ExamBean {
    private int examId;
    private String title;
    private String format;
    private String duration;
    // date-time with a timezone?
    private LocalDateTime dueDate;

    public void setExamId(int examId) {
        this.examId = examId;
    }

    public int getExamId() {
        return examId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    // make date compatible with MySQL data type
    public Timestamp getDueDate() {
        return Timestamp.valueOf(this.dueDate);
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }
}
