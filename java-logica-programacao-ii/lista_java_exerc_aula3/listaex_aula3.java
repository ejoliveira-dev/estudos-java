public class listaex_aula3 {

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
        
        /* 1. Declaração e Instanciação: Crie um array de inteiros chamado idades com capacidade para armazenar 5 valores. Depois, atribua valores diferentes para cada posição. */

        int [] idades = new int[5];
        idades [0] = 47;
        idades [1] = 2;
        idades [2] = 89;
        idades [3] = 16;
        idades [4] = 23;

    }

    public static void ex2() {
        
        /* 2.  Inicialização Direta: Crie um array de String chamado nomes contendo os seguintes nomes: Ana, Carlos, João, Maria e Pedro. Depois, imprima o primeiro e o último nome.*/

        String [] nomes = {"Ana", "Carlos", "João", "Maria", "Pedro"};
        System.out.println(nomes[0] + " e " + nomes[4]);
    }

    public static void ex3() {
        
        /* 3. Dado o array: int[] numeros = {10, 20, 30, 40, 50};
        Mostre na tela: o valor da posição 0, o valor da posição 2, o valor da posição 4.*/

        int[] numeros = {10, 20, 30, 40, 50};
        System.out.println("Posição 0: " + numeros[0] + ", posição 2: " + numeros[2] + " e posição 4: " + numeros[4] + ".");

    }

    public static void ex4() {
        
        /* 4. Percorrendo com for: Crie um programa que declare um array com 6 números inteiros e utilize um laço for para exibir todos os valores.*/

        int[] num = {1, 6, 3, 9, 10, 56};
        for (int i = 0; i < num.length; i++) {
            System.out.println(num[i]);
        }

    }

    public static void ex5() {
        
        /* 5. Usando for-each: Crie um array de double com 5 notas de alunos e utilize o for-each para exibir todas as notas.*/

        double[] notas = {10, 10, 7.0, 10, 3.0};
        for (double nota : notas) {
            System.out.println(nota);
        }
    }

    public static void ex6() {
        
        /* 6. Crie um array de String com 4 frutas e exiba na tela quantas posições esse array possui utilizando a propriedade .length.*/

        String[] frutas = {"Mamão", "Melancia", "Acerola", "Cajá"};
        System.out.println(frutas.length);
    }

    public static void ex7() {
        
        /* 7. Crie um array com 5 números inteiros e faça um programa que calcule e exiba a soma de todos os elementos.*/

        int[] num = {5, 7, 9, 123, 50};
        int soma = 0;
        for (int i = 0; i < num.length; i++) {
            soma = soma + num[i];
        }
        System.out.printf("%d", soma);
    }

    public static void ex8() {
        
        /* 8. Crie um array com 7 números inteiros e desenvolva um programa que descubra e mostre qual é o maior número armazenado.*/

        int[] numeros = {3, 17, 90, 55, 165, 33, 1286};
        int maior_numero = numeros[0]; // assumir que o primeiro número do array é o maior.

        for (int numero_atual : numeros) {
            if (numero_atual > maior_numero) {
                maior_numero = numero_atual;
            }
        }
        System.out.println("\nO maior número do array é: " + maior_numero);
    }

    public static void ex9() {
        
        /* 9. Erro de Índice: Analise o código abaixo e explique qual erro acontecerá e porque esse erro acontece.*/

        /* int[] valores = new int[5];

        valores[5] = 100; */

        /* RESPOSTA = Ao rodar esse código, aparecerá essa mensagem de erro: ArrayIndexOutOfBoundsException, isso porque o código tenta colocar o valor 100 no índice de número 5. Vale ressaltar que por mais que ao criar o array se crie 5 posições, um array se inicia com o indíce 0, fazendo que o maior indíce seja 4 e não cinco e dê erro na hora da execução. */

    }

    public static void ex10() {
        
        /* 10. Arrays de Diferentes Tipos: Crie: um array de boolean chamado status, um array de double chamado precos, um array de String chamado produtos. Inicialize cada um com pelo menos 3 valores e imprima todos na tela.*/

        boolean[] status = {true, false, true};
        double[] precos = {30.0, 54.0, 78.0};
        String[] produtos = {"1kg de Queijo", "Picanha", "Ovo de Páscoa"};
        System.out.println("Produto: " + produtos[0] + ", R$" + precos[0] + ", status: " + status[0]);
        System.out.println("Produto: " + produtos[1] + ", R$" + precos[1] + ", status: " + status[1]);
        System.out.println("Produto: " + produtos[2] + ", R$" + precos[2] + ", status: " + status[2]);
    }
  
}
