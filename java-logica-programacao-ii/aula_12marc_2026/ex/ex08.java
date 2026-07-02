package ex;

// 8. Declare 3 variáveis inteiras: a, b e c. Utilize if para descobrir qual é o maior número entre os três.

public class ex08 {
    public static void main(String[] args) {
        int a = 8;
        int b = 376;
        int c = 459;
        if (a > b && a > c) {
            System.out.println("O número declarado como 'a' é o maior.");
        }
        else if (b > a && b > c) {
            System.out.println("O número declarado como 'b' é o maior.");
        }
        else {
            System.out.println("O número declarado como 'c' é o maior.");
        }
    }
}
