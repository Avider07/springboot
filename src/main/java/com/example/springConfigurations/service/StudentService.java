package com.example.springConfigurations.service;

import com.example.springConfigurations.entity.Student;
import com.example.springConfigurations.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository  studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public String createStudent(Student studentReq)


    {
        Student studentResp= studentRepository.save(studentReq);  //this save method is provided by JPARespostory



        return "one more step to go to student repostory and creation then suucessfull";
       // return studentRepository.save(student);
    }
}
