package ex;

// 4. Crie um programa que declare uma variável int numero e utilize if e else para verificar se o número é: par ou impar.

public class ex04 {
    public static void main(String[] args) {
        int numero = 7;
        if (numero % 2 == 0) {
            System.out.println("Esse número é par.");
        }
        else {
            System.out.println("Esse número é ímpar.");
        }
    }
}
