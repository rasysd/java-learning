import java.util.Scanner;  //importando Scanner

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe seu nome");
        String nome = entrada.next(); // palavra usada em Scanner deve ser usada na hora de usar a entrada!!
        System.out.println("informe a sua idade");
        int idade = entrada.nextInt(); // ao usar numeros ou qualquer outro valor primitivo escrever após o next !
        System.out.printf("Olá %s sua idade é %s \n", nome, idade); // utilizando printf
    }
}
