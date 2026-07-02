package ex;

// 14. Crie um programa e declare uma variável int ano e use if para verificar se o ano é bissexto.

public class ex14 {
    public static void main(String[] args) {
        int ano = 2005;
        if (ano % 4 == 0) {
            System.out.printf("O ano de %d é/foi bissexto!\n", ano);
        }
        else {
            System.out.printf("O ano de %d não é/foi bissexto!\n", ano);
        }
    }
}
