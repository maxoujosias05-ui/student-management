package com.gestion.student_management.controller;


import com.gestion.student_management.entity.Student;
import com.gestion.student_management.service.StudentService;

import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {



    private final StudentService studentService;



    public StudentController(StudentService studentService) {

        this.studentService = studentService;

    }




    // Liste des étudiants
    @GetMapping
    public List<Student> getAllStudents(){

        return studentService.getAllStudents();

    }




    // Ajouter un étudiant
    @PostMapping
    public Student createStudent(@RequestBody Student student){

        return studentService.saveStudent(student);

    }




    // Statistique Dashboard
    @GetMapping("/dashboard/count")
    public long countStudents(){

        return studentService.countStudents();

    }





    // Modifier un étudiant
    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @RequestBody Student student
    ){

        return studentService.updateStudent(id, student);

    }





    // Supprimer un étudiant
    @DeleteMapping("/{id}")
    public String deleteStudent(
            @PathVariable Long id
    ){

        studentService.deleteStudent(id);

        return "Étudiant supprimé avec succès";

    }





    // Chercher un étudiant par ID
    @GetMapping("/{id}")
    public Student getStudentById(
            @PathVariable Long id
    ){

        return studentService.getStudentById(id)
                .orElse(null);

    }


}