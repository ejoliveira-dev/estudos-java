package ex; // Isso apenas significa que essa classe/arquivo pertence ao pacote/pasta 'ex' (nesse caso).
 
// 1. Declare una variável inteira chamada idade, atribua um valor a ela, e utilize if para verificar se a pessoa é maior de idade ou não. Caso não seja, não mostre nada na tela.

public class ex01 {
    public static void main(String[] args) {
        int idade = 9;
        if (idade >= 18) {
            System.out.println("Maior de idade.");
        }
        else {
            System.out.println("");
        }
    }
}
