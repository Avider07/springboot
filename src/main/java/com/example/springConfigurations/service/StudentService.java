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

    public Student createStudent(Student studentReq)


    {
        Student studentResp= studentRepository.save(studentReq);  //this save method is provided by JPARespostory



        return studentResp;
       // return studentRepository.save(student);
    }
}
