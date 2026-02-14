package com.klu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component   // makes this class a Spring bean
public class Student {

    @Autowired   // injects Course automatically
    private Course course;
  

    public void display() {
        System.out.println("Course: " + course.getCourseName());
        
    }
}