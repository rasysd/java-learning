package javaestudos.fundamentos;

import java.util.Scanner;

public class Condicionais {
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        System.out.println("Informe seu nome:");
        var nome = entrada.next();
        System.out.println("Informe sua idade:");
        var idade = entrada.nextInt();

        if (idade >= 18){
            System.out.printf("%s, Você tem %d anos e pode dirigir!\n", nome, idade);
        } else {
            System.out.println("Você não pode dirigir !!!");
        }
    }
}
