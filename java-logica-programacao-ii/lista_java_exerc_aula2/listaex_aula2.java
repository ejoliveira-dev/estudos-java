import java.util.Scanner;

public class listaex_aula2 {
    
    public static void main(String[] args) {
        ex1();
        ex2();
        ex3();
        ex4();
        ex5();
        ex6();
        ex7();
        ex8();
        ex9();
        ex10();
    }

    public static void ex1() {
        
        /* 1. Crie um programa que utilize a estrutura while para exibir na tela os números de 1 a 10. */

        int i = 1;
        while (i < 11) {
            System.out.println(i);
            i++;
        }

    }

    public static void ex2() {
        
        /* 2. Utilizando while, crie um programa que mostre todos os números pares de 0 até 20.*/

        int i = 0;
        while (i < 21) {
            if (i % 2 == 0) {
                System.out.println(i); 
            }
            i = i + 1;  
        }

    }

    public static void ex3() {
        
        /* 3. Utilize while para calcular e mostrar a soma dos números de 1 até 100.*/

        int i = 1;
        int soma = 0; // também pode ser escrita: soma += i.
        while (i < 101) {
            soma = soma + i;
            i++;
        }
        System.out.println(soma);
    }

    public static void ex4() {
        
        /* 4. Crie um programa utilizando do while que exiba uma contagem regressiva de 10 até 1.*/

        int i = 10;
        while (i >= 1) {
            System.out.println(i);
            i--;
        }
    }

    public static void ex5() {
        
        /* 5. Crie um programa que peça ao usuário um número maior que zero. Enquanto o usuário digitar um número menor ou igual a zero, o programa deve pedir novamente.

        Utilize do while.*/

        Scanner input = new Scanner(System.in);
        int num;

        do {
            System.out.println("Digite um número maior que zero: ");
            num = input.nextInt();
        }
        while (num <= 0); 

        System.out.printf("Número escolhido: %d.", num);

    }

    public static void ex6() {
        
        /* 6. Crie um programa que utilize for para mostrar a tabuada do número 5. Exemplo esperado: 5 x 1 = 5... */

        for (int i = 1; i < 11; i++) {
            int resultado = 5 * i;
            System.out.printf("\n5 x %d = %d.", i, resultado);
        }
    }

    public static void ex7() {
        
        /* 7. Utilizando for, crie um programa que calcule e exiba a soma de todos os números de 1 até 50.*/

        int soma = 0;
        for (int i = 1; i < 51; i++) {
            soma = soma + i;
            i++;
        }
        System.out.printf("\n%d.", soma);
    }

    public static void ex8() {
        
        /* 8. Utilize for para mostrar todos os números ímpares entre 1 e 30.*/

        for (int i = 1; i < 31; i++) {
            if (i % 2 != 0) {
                System.out.printf("\n%d.", i);
            }
        }
    }

    public static void ex9() {
        
        /* 9. Percorra um vetor: Crie um vetor contendo os seguintes números: 10, 20, 30, 40, 50.*/

        int [] canetas = {10, 20, 30, 40, 50};
        for (int tamanho: canetas) {
            System.out.println("\nO tamanho da caneta é: " + tamanho);
        }
    }

    public static void ex10() {
        
        /* 10. Soma com vetor: Crie um vetor com os números: 5, 8, 12, 3, 7. */

        int soma = 0;
        int [] carteira = {5, 8, 12, 3, 7};
        for (int valor: carteira) {
            soma = soma + valor; 
        }
        System.out.println(soma);
    }
}
