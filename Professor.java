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
public class Professor {
   private String nome;
   private String cpf;
   private int idade;
   private String genero;
   private double salario;
   
   private ArrayList<Disciplina> disciplinas = new ArrayList<>();
   private ArrayList<Turma> turmas = new ArrayList<>();
   private ArrayList<Aluno> alunos = new ArrayList<>();
   
   public Professor(String nome, String cpf, int idade, String genero, double salario){
       this.nome = nome;
       this.cpf = cpf;
       this.idade = idade;
       this.genero = genero;
       this.salario = salario;
       
   }
   public String getNome() {return nome;}
   public void verificarDisciplinas(){
       System.out.println("\nDisciplinas do professor " + nome + ":");
       disciplinas.forEach(d -> System.out.println("- " + d.getNome()));
   }
   public void inserirNotas(Aluno alunos, double[] notas){
       alunos.setNotas(notas);
       System.out.println("Notas inseridas para o aluno " + alunos.getNome());
   }
   public void colocarPresenca(Aluno alunos){
       System.out.println("Presenca redistrada pata " + alunos.getNome());
   }
   public void verificarCronograma(){
       System.out.println("\nCronograma:");
       disciplinas.forEach(d -> System.out.println("- " + d.getNome() + " as " + d.getHorario()));
   }
   public void verificarPresenca(Aluno aluno){
       System.out.println("Presenca do " + aluno.getNome() + ": nao colocado.");
   }
   public void definirSituacaoAcadenica(Aluno alunos){
       double media = 0;
       for (double n : alunos.getNotas()) media += n;
media /=4;
       System.out.println("\nSituacao do aluno " + alunos.getNome() + ":");
       
       if (media >=7)
           System.out.println("APROVADO");
       else if (media >=5)
           System.out.println("RECUPERACAO");
       else
           System.out.println("REPROVADO");
       
   }
}

