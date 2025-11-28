/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package caixaeletronico;

import java.util.Scanner;


public class Caixaeletronico {

    
    public static void main(String[] args) {
        int total = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("##### REALIZAR CADASTRO #####");
        
        System.out.println("Informe seu nome: ");
        String nome = sc.nextLine();
        
        System.out.println("Informe seu CPF: ");
        String CPF = sc.nextLine();
        
        System.out.println("Informe o valor do deposito: ");
        double deposito = sc.nextDouble();
        
        menu(nome,CPF,deposito, total);
    }
    public static void menu(String nome, String CPF, double deposito, double total){
        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        do {
        System.out.println("Escolha uma opcao");
        System.out.println("1. DEPÓSITO");
        System.out.println("2. SAQUE");
        System.out.println("3. EXTRATO");
        System.out.println("0. SAIR");
        opcao = sc.nextInt();
        
        
        switch (opcao) {
            case 1:
               total = depositar(deposito,total);    
                break;
            case 2:
               total = sacar(total);
            break;
            case 3:
                extrato(total);
                sc.nextLine();
            break;    
            case 0:
               System.exit(0);
               break;
            default: 
                System.out.println("Encerrar programa");
        }
        }while (opcao != 0);
    
    }
    public static double depositar(double deposito, double total){
    Scanner sc = new Scanner(System.in);
        System.out.println("Digite o valor que voce deseja depositar:");
    double depositoNovo = sc.nextDouble();
    total = deposito + depositoNovo;
    return total;
    }
    public static double sacar(double total){
    Scanner sc = new Scanner(System.in);
        System.out.println("Digite o valor que voce deseja sacar:");
    double valorSaque = sc.nextDouble();
        if (valorSaque > total) {
    total = valorSaque - total;
    }else{
    total = total - valorSaque;        
        }
    return total;
    }
    public static void extrato(double total){
        System.out.println("Valor Total: " + total);
    }
    
}
