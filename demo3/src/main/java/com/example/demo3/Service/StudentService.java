package com.example.demo3.Service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.demo3.DAO.StudentDAO;
import com.example.demo3.model.Student;
@Service 
public class StudentService {
    private final StudentDAO dao;

    public StudentService(StudentDAO dao){
        this.dao=dao;
    }
    public Student addStudent(Student student){
        return dao.saveStudent(student);
    }
    public List<Student> getAllStu(){
        return dao.getAllStudents();
    }
    public Student getStuById(int id){
        return dao.getStudentById(id);
    }
    public void deleteStuByID(int id){
        dao.deleteStudentById(id);

    }
    public Student updateStu(int id,Student student){
        return dao.updateStudent(id,student);
    }
    
}
