package com.proctorhub.beans;
import java.time.LocalDateTime;

/**
 * Bean to represent Exam Entity
 * @author Miranda
 */
public class ExamBean {
    private String name;
    private String format;
    private String duration;
    // date-time with a timezone?
    private LocalDateTime dueDate;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }
}
