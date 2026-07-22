package com.gestion.student_management.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;



@Entity
@Table(name = "students")
public class Student {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, unique = true)
    private String matricule;


    @Column(nullable = false)
    private String nom;


    @Column(nullable = false)
    private String prenom;


    @Column(nullable = false, unique = true)
    private String email;


    private String telephone;


    private String filiere;


    private String niveau;



    @CreationTimestamp
    @Column(name = "date_creation", updatable = false)
    private LocalDateTime dateCreation;




    public Student() {

    }




    public Long getId() {
        return id;
    }



    public String getMatricule() {
        return matricule;
    }


    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }



    public String getNom() {
        return nom;
    }


    public void setNom(String nom) {
        this.nom = nom;
    }



    public String getPrenom() {
        return prenom;
    }


    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }



    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }



    public String getTelephone() {
        return telephone;
    }


    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }



    public String getFiliere() {
        return filiere;
    }


    public void setFiliere(String filiere) {
        this.filiere = filiere;
    }



    public String getNiveau() {
        return niveau;
    }


    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }



    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

}
