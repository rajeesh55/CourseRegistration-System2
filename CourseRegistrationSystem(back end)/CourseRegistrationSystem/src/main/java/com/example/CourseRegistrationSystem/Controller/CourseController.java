package com.example.CourseRegistrationSystem.Controller;

import com.example.CourseRegistrationSystem.Model.Course;
import com.example.CourseRegistrationSystem.Model.CourseRegistry;
import com.example.CourseRegistrationSystem.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// File: CourseController.java
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500") // Enable CORS for your frontend port!


public class CourseController {

    @Autowired
    CourseService courseService;

    @GetMapping("/course")
    public List<Course> availableCourses(){
        System.out.println("Herer");
       return courseService.availableCourses();

    }
    @GetMapping("courses/enrolled")
    public List<CourseRegistry>enrolledStudents(){
        return courseService.enrolledStudents();
    }


    @PostMapping("/courses/register")
    public String enrollCourse(@RequestParam("name") String name,
                               @RequestParam("emailId") String emailId,
                               @RequestParam ("courseName") String courseName){
        //To get the enrolled courses
        List<CourseRegistry> courseRegi= courseService.enrolledStudents();

        for(CourseRegistry model: courseRegi){
            if(null != model.getEmailid()) {
                if (model.getCourseName().equals(courseName)
                        && model.getName().equals(name)
                        && model.getEmailid().equals(emailId)) {
                    return "User Course already exist " + courseName;
                }
            }
        }

         courseService.enrollCourse(name,emailId,courseName);
          return "Congratulations!"+" "+name+" "+"Enrollment Successful for"+" "+courseName;
    }

}
