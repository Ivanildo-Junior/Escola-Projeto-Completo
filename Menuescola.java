/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula3;

import java.util.Scanner;

/**
 *
 * @author IVANILDODESANTANAJUN
 */
public class Menuescola {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Escola escola = new Escola("Escola", "diretor Junior");
        int op;
        do{
            System.out.println("\n MENU ESCOLAR ");
            System.out.println("1 - Matricular aluno");
            System.out.println("2 - Expulsar aluno ");
            System.out.println("3 - Contratar professor ");
            System.out.println("4 - demitir professor ");
            System.out.println("5 - contratar colaborador ");
            System.out.println("6 - Definir escala colaborador ");
            System.out.println("0 - Sair ");
            
            op = sc.nextInt();
            sc.nextLine();
            
            switch(op){
                case 1:
                    System.out.println("Nome:  ");
                    String n = sc.nextLine();
                    escola.matricularAluno(new Aluno(n, " 000 ", 0, " N/A ", " N/A ", " 000 "));
                    break;
                    
     
                case 2:
                    System.out.println("Nome do aluno ");
                    escola.expulsarAluno(sc.nextLine());
                    break;
                    
                case 3:
                    System.out.println("Ptofessor: ");
                    escola.contratarProfessor(new Professor(sc.nextLine(), "000", 0, "N/A", 0.0));
                    break;
                    
                case 4:
                    System.out.println("Ptofessor: ");
                    escola.demitirProfessor(sc.nextLine());
                    break;
                    
                    case 5:
                    System.out.println("Colaborador: ");
                    escola.contratarColaborador(new Colaborador(sc.nextLine(), "000", 0, "N/A", "Auxiliar", 1200));
                    break;
                    
                    case 6:
                        System.out.println("Nome do Colaborador: ");
                        String col = sc.nextLine();
                        System.out.print("Nova escala");
                        escola.definirEscalaColaborador(col, sc.nextLine());
                        break;
                        
                    case 0:
                        System.out.println("Saindo...");
                        
                    default:
                        System.err.append("Opcao invalida");
               
            }
            
        }while (op != 0);
        
        sc.close();
        
        }
}
