/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula3;

import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author IVANILDODESANTANAJUN
 */
public class Disciplina {
   private String nome;
   private String horario;
   private ArrayList<Professor> professor = new ArrayList<>();
   private ArrayList<Turma> turma = new ArrayList<>();
   private ArrayList<Aluno> aluno = new ArrayList<>();
   
   public Disciplina(String nome, String horario){
       this.nome = nome;
       this.horario = horario;
       
   }
   public String getNome() {return nome;}
   public String getHorario() {return horario;}
   public void exibirGradeDeHorario(){
       System .out.println("Horario da disciplina " + nome + ":");
       
       professor.forEach(p -> System.out.println("- " + p.getNome()));
   }
}



   
