/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula3;

/**
 *
 * @author IVANILDODESANTANAJUN
 */
public class Colaborador {
   private String nome;
   private String cpf;
   private int idade;
   private String genero;
   private String cargo;
   private double salario;
   private String escala = "Nao definida";
   
   public Colaborador(String nome, String cpf, int idade, String genero, String cargo, double salario){
       this.nome = nome;
       this.cpf = cpf;
       this.idade = idade;
       this.genero = genero;
       this.cargo = cargo;
       this.salario = salario;
   }
   public String gerNome(){return nome;}
   public void verificarEscala(){
       System.out.println("Escala de " + nome + ": " + escala);
   }
   public void baterPonto(){
       System.out.println("Ponto registrado para " + nome);
   }
   public void definirEscala(String escala){
       this.escala = escala;
   }

    Object getNome() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

