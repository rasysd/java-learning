package javaestudos.fundamentos;

import java.util.Scanner;

public class RepeticaoWhile {
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);
        var name = "";
        while (!name.equalsIgnoreCase("exit")){
            System.out.println("Digite um nome:");
            name = entrada.next();
            System.out.println(name);

        }
    }
}
// no DO WHILE é garantido que seu codigo vai rodar ao menos uma vez !!!
// usando apenas o WHILE caso queira cancelar o codigo apenas cancela