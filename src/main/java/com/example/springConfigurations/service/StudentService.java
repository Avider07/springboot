package com.example.springConfigurations.service;

import com.example.springConfigurations.entity.Student;
import com.example.springConfigurations.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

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
    public Student getStudentById(Long id)
    {
        Optional<Student> studentResp= studentRepository.findById(id);//optional is used because if the student with the given id is not found then it will return an empty  object instead of null. So we can check if the optional object is empty or not and then return the student object or null accordingly.
        if (studentResp.isPresent())
        {
            return studentResp.get();
        }
        else
        {
            return null;
        }

    }
}
