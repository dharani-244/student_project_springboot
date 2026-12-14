package com.example.demo3.DAO;
import java.util.List;
import org.springframework.stereotype.Component;

import com.example.demo3.Repository.StudentRepository;
import com.example.demo3.model.Student;
@Component //to take bulit in function
public class StudentDAO {
    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository){
        this.repository=repository;
    }
    //to insert a row into table  and save is a in-built funtion in jpa
    public Student saveStudent(Student student){
        return repository.save(student);
    }
    //retrive all rows in table
    public List<Student> getAllStudents(){
        return repository.findAll();
    }
    //get values by id
    public Student getStudentById(int id){
        return repository.findById(id).get();
    }
    public void deleteStudentById(int id){
         repository.deleteById(id);
    }
    public Student updateStudent(int id ,Student student){
        Student olddata=repository.findById(id).orElseThrow();

        olddata.setName(student.getName());
        olddata.setDepartment(student.getDepartment());
        olddata.setAge(student.getAge());
        return repository.save(olddata);
    }
    
}
