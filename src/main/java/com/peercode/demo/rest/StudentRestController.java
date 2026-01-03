package com.peercode.demo.rest;


import com.peercode.demo.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")

public class StudentRestController {


    private List<Student> theStudents;

    // define @PostConstruct to load the student data ... only once

    @PostConstruct
    public void loadData(){
        theStudents = new ArrayList<>();
        theStudents.add(new Student("Malik","Yaseen"));
        theStudents.add(new Student("Pir","Sulaiman"));
        theStudents.add(new Student("Abdul","kakki"));

    }

    // define endpoints for "/students" return a list of students we have



    @GetMapping("/students")
    public List <Student> getStudents(){

        return theStudents;
    }
    @GetMapping("/students/{studentId}")
    public Student getStudent (@PathVariable int studentId){//variable should match
                                                             // as studentId is

        // just index into the list

        // check the student id again list size
        if ((studentId >= theStudents.size()) || (studentId < 0)){
            throw new StudentNotFoundException("Student id not found " +studentId);
        }


        return theStudents.get(studentId);

    }

    // Add an exceptional handler using @ExceptionalHandler
    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleException(StudentNotFoundException exc){
        // create a StudentErrorResponse
        StudentErrorResponse error = new StudentErrorResponse();
        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());

        // Return ResponseEntity


        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }

    //Add exception for handling any type of error i mean all
    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleException(Exception exc){
        // create a StudentErrorResponse

        StudentErrorResponse error = new StudentErrorResponse();
        error.setStatus(HttpStatus.NOT_FOUND.BAD_REQUEST.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());


        // Return ResponseEntity

        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);

    }
}
















