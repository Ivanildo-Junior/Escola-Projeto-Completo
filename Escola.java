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
public class Escola {
   private String nome;
   private String diretor;
   private ArrayList<Professor> professores = new ArrayList<>();
   private ArrayList<Aluno> alunos = new ArrayList<>();
   private ArrayList<Turma> turmas = new ArrayList<>();
   private ArrayList<Colaborador> colaboradores = new ArrayList<>();
   
   public Escola(String nome, String diretor){
       this.nome = nome;
       this.diretor = diretor;
   }
   public void matricularAluno(Aluno a){
       alunos.add(a);
       System.out.println("Aluno " + a.getNome() + " matriculado");
   }
    public void expulsarAluno(String nome){
        alunos.removeIf(a -> a.getNome().equalsIgnoreCase(nome));
        System.out.println("Aluno removido");
    }
    public void contratarProfessor(Professor p){
        professores.add(p);
        System.out.println("Professor contratado");
    }
    public void orientarAluno(String nome){
        System.out.println("Aluno " + nome + "orientar pelo professor");
    }
    public void demitirProfessor(String nome){
        System.out.println("professor demitido");
    }
    public void suspenderProfessor(String nome){
        System.out.println("Professor " + nome + "supenso");
    }
    public void contratarColaborador(Colaborador C){
       Colaborador c = null;
        colaboradores.add(c);
        System.out.println("Colaborador contratado.");
    }
    public void demitirColaborador(String nome){
        colaboradores.removeIf(c -> c.getNome().equals(nome));
        System.out.println("Colaborador demitido");
    }
    public void definirEscalaColaborador(String nome, String escala){
        for (Colaborador c : colaboradores){
            if (c.getNome().equals(nome)){
                c.definirEscala(escala);
                System.out.println("Escala definida");
            }
        }
    }
}

