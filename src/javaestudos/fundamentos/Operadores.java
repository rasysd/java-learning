package javaestudos.fundamentos;

import java.util.Scanner;

public class Operadores {
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        System.out.println("Digite seu primeiro valor:");
        int x = entrada.nextInt();
        System.out.println("Digite o segundo valor:");
        int y = entrada.nextInt();
        System.out.printf("%s + %s é igual a %s", x, y, (x + y)); // Sem necessidade de criar uma variável já que gasta espaço
        System.out.printf("%nA potência de %s é %.2f", y, Math.pow(y, 2));
        System.out.printf("%nA raiz de %s é %.2f", y, Math.sqrt(y));
    }  // operadores ( +(soma) -(subtração valor quebrado é utilizar FLOAT, ao inves de INT) /(divisão) *(multiplicação) %(resto de uma divisão)
}
/*
Ordem de precedencia e em ordem a qual foi colocada.
()[]
* /
+ -
 */