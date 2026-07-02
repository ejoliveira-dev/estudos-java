package ex;

// 13. Crie um programa que declare duas variáveis e utilize switch para realizar a operação. Mostre na tela o resultado da operação.

public class ex13 {
    public static void main(String[] args) {
        double num1 = 7;
        double num2 = 9;
        char operador = '*';
        double resultado;

        switch (operador) {
            case '*':
                resultado = num1 * num2;
                System.out.printf("O resultado é: %.2f\n", resultado); // %f é o coiso pra colocar algo em double.
                break;
            case '/':
                resultado = num1 /  num2;
                System.out.println("O resultado é: " + resultado); // outra forma, mas não fica com duas casas decimais.
                break;
            case '+':
                resultado = num1 + num2;
                System.out.printf("O resultado é: %.2f\n", resultado); 
                break;
            case '-':
                resultado = num1 - num2;
                System.out.printf("O resultado é: %.2f\n", resultado); 
                break;
            default:
                break;
        }
    }
}
