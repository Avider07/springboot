package com.example.springConfigurations.controller;


import com.example.springConfigurations.entity.Student;
import com.example.springConfigurations.service.StudentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController   //ths annotation is used to mark a class as a controller where every method returns a domain object instead of a view. It is shorthand for including both @Controller and @ResponseBody annotations. It is used to create RESTful web services using Spring MVC.

//this annotatoon is same as generic @Component annotation. It is used to mark a class as a Spring bean but also specifies that the class is a controller


@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/create")
    String createStudent(@RequestBody Student student) //this annotation is used to map http post request json body to a object ,here object is student

            //jackson library is used to map this json as object
    {
        System.out.println("inside createStudent method");
        studentService.createStudent(student);
        return "Student created successfully";
    }
}
