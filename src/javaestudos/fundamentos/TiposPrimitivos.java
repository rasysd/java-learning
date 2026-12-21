package javaestudos.fundamentos;

import java.util.Scanner;

public class TiposPrimitivos {
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        System.out.println("Digite o primeiro valor:");
        int x = entrada.nextInt();
        System.out.println("Digite o segundo valor:");
        int y = entrada.nextInt();
        int resp = x + y;
        System.out.printf("A sua resposta é %s", resp);
        entrada.close();
    }
}
