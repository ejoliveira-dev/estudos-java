package ex;

// 3. Declare uma variável double chamada nota e utilize if para verificar se a nota é maior ou igual a 7.

public class ex03 {
    public static void main(String[] args) {
        double nota = 7.25; // "Todo float pode virar double, mas nem todo double pode virar float".
        // o Java por padrão, trata todo número decimal como double.
        if (nota >= 7) {
            System.out.println("Aluno aprovado!");
        }
        else {
            System.out.println("Nota não atingida, verifique a nota para saber como proceder.");
        }
    }
}
