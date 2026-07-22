package com.gestion.student_management.repository;


import com.gestion.student_management.entity.Student;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;



@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {



    // Les 5 derniers étudiants
    List<Student> findTop5ByOrderByDateCreationDesc();



    // Nombre d'étudiants entre deux dates
    long countByDateCreationBetween(
            LocalDateTime debut,
            LocalDateTime fin
    );



    // Données pour le graphique
    @Query(
        "SELECT FUNCTION('DATE', s.dateCreation), COUNT(s) " +
        "FROM Student s " +
        "GROUP BY FUNCTION('DATE', s.dateCreation) " +
        "ORDER BY FUNCTION('DATE', s.dateCreation)"
    )
    List<Object[]> countStudentsByDate();



}