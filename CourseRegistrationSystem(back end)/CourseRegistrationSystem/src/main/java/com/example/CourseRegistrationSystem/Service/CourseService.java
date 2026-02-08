package com.example.CourseRegistrationSystem.Service;

import com.example.CourseRegistrationSystem.Model.Course;
import com.example.CourseRegistrationSystem.Model.CourseRegistry;
import com.example.CourseRegistrationSystem.repository.CourseRegistryRepo;
import com.example.CourseRegistrationSystem.repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepo courseRepo;

    @Autowired
    CourseRegistryRepo courseRegistryRepo;

    public List<Course> availableCourses() {
        System.out.println("Here");
       return courseRepo.findAll();
    }

    public List<CourseRegistry> enrolledStudents() {

        List<CourseRegistry> registr = courseRegistryRepo.findAll();
        return registr;
    }

    public void enrollCourse(String name, String emailId, String courseName) {

       CourseRegistry courseRegistry = new CourseRegistry(name,emailId,courseName);
       courseRegistryRepo.save(courseRegistry);
    }

}
