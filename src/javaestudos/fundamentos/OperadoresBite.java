package javaestudos.fundamentos;

public class OperadoresBite {
    public static void main(String[] args) {
        var x = 6;
        var y = Integer.toBinaryString(x);
        System.out.printf("Primeiro numero da operação %s (representação binaria %s)\n", x, y);
        var x2 = 5;
        var y2 = Integer.toBinaryString(x2);
        System.out.printf("O segundo numero da operação %s (representação binaria %s)\n", x2, y2);
    }
}
// representação binaria