package javaestudos.fundamentos;

import java.util.Scanner;

public class Logicos {
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        System.out.println("Quantos anos você tem ?");
        int age = entrada.nextInt();
        var drive = age >= 18;
        System.out.printf("Você pode dirigir? \n%s", drive);  // funcionamento de saber se pode dirigir !!
        entrada.close();
    }
}
