package ex;

// 7. Declare uma variável double nota e utilize else if para verificar o desempenho.

public class ex07 {
    public static void main(String[] args) {
        double nota = 4.77;
        if (nota >= 9) {
            System.out.println("Excelente!");
        }
        else if (nota >= 7) {
            System.out.println("Bom.");
        }
        else if (nota >= 5) {
            System.out.println("Regular.");
        }
        else if (nota < 5) {
            System.out.println("Reprovado.");
        }
    }
}
