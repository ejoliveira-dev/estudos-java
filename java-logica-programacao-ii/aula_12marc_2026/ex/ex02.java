package ex; 

// 2. Declare duas variáveis inteiras chamadas numero1 e numero2 e utilize if para verificar qual número é maior e exiba o resultado.

public class ex02 {
    public static void main(String[] args) {
        int numero1 = 5;
        int numero2 = 27;
        if  (numero1 > numero2) {
            System.out.println("O maior número é: " + numero1); // uma das maneiras de formatar; imprime texto simples.
        }
        else if (numero2 > numero1) {
            System.out.printf("O maior número é: %d\n", numero2); // segunda forma para formatar; permite a formatação.
        }
    }
}
