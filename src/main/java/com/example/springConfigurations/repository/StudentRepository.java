package com.example.springConfigurations.repository;

import com.example.springConfigurations.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;


//@Repository
//public interface StudentRepository extends JpaRepository<Student, Long> {
//}

//reason for commenting out the above code is because we are not using any database in this project so we dont need to use JpaRepository and also we are not using any database so we dont need to use @Repository annotation because it is used to mark a class as a repository which is used to access the database. So we will create a simple class and mark it as @Component so that it can be managed by Spring IoC container.

//AND IF USING ABOVE THEN GETTIN ERROR ITS REASON IS StudentService requires a StudentRepository, but no bean for that interface is being created. StudentRepository extends JpaRepository, which Spring Data implements only when JPA repository and datasource infrastructure are available; your application explicitly excludes datasource auto-configuration in SpringConfigurationsApplication.java. Adding @Component or @Repository to the interface does not provide an implementation.

@Component
public class StudentRepository{
    void print(){
        System.out.println("inside student repository");
    }
}


