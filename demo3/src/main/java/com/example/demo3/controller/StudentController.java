package com.example.demo3.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo3.Service.StudentService;
import com.example.demo3.model.Student;
@CrossOrigin (origins = "*")
@RestController 
public class StudentController {

    public final StudentService service;
    public StudentController(StudentService service){
        this.service=service;
    }
    @GetMapping ("/hello")
    public String calling(){
        return "Hello";
    }
    @PostMapping 
    public Student addStudent(@RequestBody Student name){
        return service.addStudent(name);
        }
    
    @GetMapping ("/getStudent")
    public List<Student> getAll(){
        return service.getAllStu();
    }
    @GetMapping ("/getid")
    public Student getByID(@RequestParam int id){     // we can use both requestparam and pathvariable
        return service.getStuById(id);
    }
    @GetMapping ("/getid/{id}")
    public Student getByyID(@PathVariable int id){
        return service.getStuById(id);
    }
    @DeleteMapping ("/delete/{id}")
    public String deleteId(@PathVariable int id){
        try{
        service.deleteStuByID(id);
        return "deleted successfull";
        }catch(Exception e){
            return "error";
        }

    }
    @PutMapping ("/update/{id}")
    public Student update(@PathVariable int id,@RequestBody Student student){
        return service.updateStu(id, student);

    }
    
}
