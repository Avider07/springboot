package com.example.springConfigurations.repository;

import com.example.springConfigurations.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;


@Repository  //if we dont want to implment any methods of our own then we dont need this reposttory aanotation because spring boot will automatically create the class of this interface and will provide the implementation of the methods of this interface. But if we want to implement any methods of our own then we need to use this annotation because spring boot will not create the class of this interface and will not provide the implementation of the methods of this interface. So we need to create the class of this interface and provide the implementation of the methods of this interface.



public interface StudentRepository extends JpaRepository<Student, Long> //this Student is the entity class and Long is the type of primary key of that entity class

    //we have predefined jpa methods in JpaRepository interface which we can use to perform crud operations on the entity class. We can also define our own custom methods in this interface. This interface is a generic interface which takes two parameters, first is the entity class and second is the type of primary key of that entity class.



    //here this is a interface so in order to call the methods of this interface we need to create a class and override the methods of this interface but we dont need to create the class of the studentRepository interface because spring boot will automatically create the class of this interface and will provide the implementation of the methods of this interface.
{

}



