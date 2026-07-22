package com.gestion.student_management.controller;


import com.gestion.student_management.service.StudentService;


import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;



@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {



    private final StudentService studentService;




    public DashboardController(StudentService studentService){

        this.studentService = studentService;

    }






    @GetMapping
    public Map<String,Object> dashboard(){

        return studentService.getDashboardData();

    }







    // API graphique
    @GetMapping("/chart")
    public List<Object[]> chart(){

        return studentService.getStudentsByDate();

    }



}