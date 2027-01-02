package javaestudos.fundamentos;

import java.util.Scanner;

public class CondicionalSwitch {
    public static void main(String[] args) {

        var entrada = new Scanner(System.in);
        System.out.println("Informe um numero de 1 à 7");
        var option = entrada.nextInt();
        switch (option){
            case 1 -> System.out.println("Domingo");
            case 2 -> System.out.println("Segunda");
            case 3 -> System.out.println("Terça"); // Utilizando -> não é necessario usar break
            case 4 -> System.out.println("Quarta");
            case 5 -> System.out.println("Quinta");
            case 6 -> System.out.println("Sexta");
            case 7 -> System.out.println("Sabado");
            default -> System.out.println("Opção invalida");
        }
    }
}
