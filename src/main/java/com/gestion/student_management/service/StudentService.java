package com.gestion.student_management.service;


import com.gestion.student_management.entity.Student;
import com.gestion.student_management.repository.StudentRepository;

import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;


import java.util.List;
import java.util.Optional;
import java.util.Map;
import java.util.HashMap;



@Service
public class StudentService {



    private final StudentRepository studentRepository;



    public StudentService(StudentRepository studentRepository){

        this.studentRepository = studentRepository;

    }






    // Tous les étudiants
    public List<Student> getAllStudents(){

        return studentRepository.findAll();

    }







    // Ajouter étudiant
    public Student saveStudent(Student student){

        return studentRepository.save(student);

    }







    // Trouver par ID
    public Optional<Student> getStudentById(Long id){

        return studentRepository.findById(id);

    }







    // Modifier
    public Student updateStudent(Long id, Student student){


        Student oldStudent = studentRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Étudiant introuvable")
                );



        oldStudent.setMatricule(student.getMatricule());

        oldStudent.setNom(student.getNom());

        oldStudent.setPrenom(student.getPrenom());

        oldStudent.setEmail(student.getEmail());

        oldStudent.setTelephone(student.getTelephone());

        oldStudent.setFiliere(student.getFiliere());

        oldStudent.setNiveau(student.getNiveau());



        return studentRepository.save(oldStudent);

    }







    // Supprimer
    public void deleteStudent(Long id){

        studentRepository.deleteById(id);

    }








    // Compter étudiants
    public long countStudents(){

        return studentRepository.count();

    }








    // Dashboard
    public Map<String,Object> getDashboardData(){


        Map<String,Object> data = new HashMap<>();


        LocalDateTime debutJour =
                LocalDateTime.of(
                        LocalDate.now(),
                        LocalTime.MIN
                );



        LocalDateTime finJour =
                LocalDateTime.of(
                        LocalDate.now(),
                        LocalTime.MAX
                );



        data.put(
                "totalStudents",
                studentRepository.count()
        );



        data.put(
                "todayStudents",
                studentRepository.countByDateCreationBetween(
                        debutJour,
                        finJour
                )
        );



        data.put(
                "latestStudents",
                studentRepository.findTop5ByOrderByDateCreationDesc()
        );



        return data;

    }







    // Données graphique
    public List<Object[]> getStudentsByDate(){

        return studentRepository.countStudentsByDate();

    }



}