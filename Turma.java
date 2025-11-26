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
public class Turma {
    private String idetificador;
    private String horario;
    private String local;
    private int limiteAluno = 40;
    private ArrayList<Aluno> aluno = new ArrayList<>();
    private ArrayList<Professor> professores = new ArrayList<>();
    
    public Turma(String identificador, String horario, String local){
        this.idetificador = identificador;
        this.horario = horario;
        this.local = local;
        
    }
    public String getIdentificador(){String identificador = null;
return identificador;}
    
    public void definirLimiteDeAluno(int limite){
        this.limiteAluno = limite;
    }
    public void inserirProfessor(Professor p){
        professores.add(p);
        System.out.println("Professor " + p.getNome() + "adicionar professor.");
        
    }
    public void inserirAluno(Aluno a){
        if (aluno.size() < limiteAluno){
            aluno.add(a);
            System.out.println("Aluno " + a.getNome() + "adicionar a turma");
            
        }else{
            System.out.println("Limite atingido");
            
        }
    }
    public void removerProfessor(Professor p){
        professores.remove(p);
    }
    public void removerAluno(Aluno a){
        aluno.remove(a);
    }
}
