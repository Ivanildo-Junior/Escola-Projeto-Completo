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
public class Aluno {
     private String nome;
     private String cpf;
     private int idade;
     private String genero;
     private String responsavel;
     private double[] notas = new double[4];
     private String matricula;
     private ArrayList<Disciplina> diciplina = new ArrayList();
     private Turma turma;
     
     public Aluno(String nome, String cpf, int idade, String geneto, String responsavel, String matricula){
         this.nome = nome;
         this.cpf = cpf;
         this.idade = idade;
         this.genero = genero;
         this.responsavel = responsavel;
         this.matricula = matricula;
         
     }
     public String getNome(){return nome;}
     public String getCpf(){return cpf;}
     public int getIdade(){return idade;}
     public String getGenero(){return genero;}
     public String getMatricula(){return matricula;}
     public Turma getTurma(){return turma;}
     public double[] getNotas() {return notas;}
     
     public void setTurma(Turma turma) {this.turma = turma;}
     public void setNotas(double[] notas){if (notas.length == 4) this.notas = notas;}
     
     public void verSuaNotas(){
         System.out.println("\nNotas do aluno" + nome + ":");
         for (int i = 0; i < notas.length; i++) {
             System.out.println("Nota " +(i + 1) + ": " + notas[i]);
         }
     }
     public void consultarFrequencias(){
         System.out.println("Frequencia ainda nao colocada");
     }
     public void consultarHistorico(){
         System.out.println("\nHistorico do aluno " + nome);
         System.out.println("Matricula: " + matricula);
         System.out.println("Responsavel:  " + responsavel);
         System.out.println("Turma: " + (turma != null? turma.getIdentificador() : "Nenhuma"));
         }
     
     public void consultarComprovanteMatricula(){
         System.out.println("\nComprovante Matricula ");
         System.out.println("Aluno: " + nome);
         System.out.println("Matricula:  " + matricula);
     }
     
     public void consultarGradeDeHorario(){
         System.out.println("\nGrade do Aluno " + nome);
         Iterable<Disciplina> disciplina = null;
         for (Disciplina d : disciplina){
             System.out.println("- " + d.getNome() + "  " + d.getHorario());
             
            
         }
         
         }
     public void adicionarDisciplina(Disciplina d){
             diciplina.add(d);
     }
}


