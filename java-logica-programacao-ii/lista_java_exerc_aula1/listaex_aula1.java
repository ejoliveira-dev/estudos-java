public class listaex_aula1 {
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

        // 1. Declare una variável inteira chamada idade, atribua um valor a ela, e utilize if para verificar se a pessoa é maior de idade (18 anos ou mais). Mostre na tela "Maior de idade" ou nada, caso não seja.

        int idade = 9;
        if (idade >= 18) {
            System.out.println("Maior de idade.");
        }
        else {
            System.out.println("");
        }
    }

    public static void ex2() {

        /* 2. Declare duas variáveis inteiras chamadas numero1 e numero2. Utilize if para verificar qual número é maior e exiba o resultado.
        
        - Exemplo de saída: O maior número é: 25. */

        int numero1 = 5;
        int numero2 = 25;
        if  (numero1 > numero2) {
            System.out.println("O maior número é: " + numero1); 
        }
        else if (numero2 > numero1) {
            System.out.printf("O maior número é: %d\n", numero2); 
        }
    }

    public static void ex3() {

        /* 3. Declare uma variável double chamada nota. Utilize if para verificar se a nota é maior ou igual a 7 e mostre "aluno aprovado" se isso acontecer. */

        double nota = 7.25; 
        if (nota >= 7) {
            System.out.println("Aluno aprovado!");
        }
        else {
            System.out.println("Nota não atingida, verifique a nota para saber como proceder.");
        }
    }

    public static void ex4() {

        /*  4. Crie um programa que declare uma variável int numero e utilize if e else para verificar se o número é par ou ímpar.*/

        int numero = 7;
        if (numero % 2 == 0) {
            System.out.println("Esse número é par.");
        }
        else {
            System.out.println("Esse número é ímpar.");
        }
    }

    public static void ex5() {

        /* 5. Declare uma variável double temperatura e utilize if e else para verificar: Se temperatura > 30 → "Está muito quente" ou caso contrário → "Temperatura agradável". */

        double temperatura = 20.7;
        if (temperatura > 30) {
            System.out.println("Está muito quente.");
        }
        else {
            System.out.println("Temperatura agradável.");
        }
    }

    public static void ex6() {

        /* 6. Declare uma variável int idade e utilize if, else if e else para classificar: Menor que 12 → Criança, Entre 12 e 17 → Adolescente, 18 ou mais → Adulto. */

        int idade = 57;
        if (idade < 12) {
            System.out.println("Criança!");
        }
        else if (idade == 12 || idade <= 17) {
            System.out.println("Adolescente.");
        }
        else {
            System.out.println("Adulto.");
        }
    }

    public static void ex7() {

        /* 7. Declare uma variável double nota e utilize else if para verificar o desempenho. */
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

    public static void ex8() {

        /* 8. Declare 3 variáveis inteiras: a, b e c. Utilize if para descobrir qual é o maior número entre os três. */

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

    public static void ex9() {

        /* 9. Crie um programa que declare uma variável char sexo e utilize if/else. */

        char sexo = 'M';
        if (sexo == 'M') {
            System.out.println("O sexo é masculino.");
        }
        else if (sexo == 'F') {
            System.out.println("O sexo é feminino.");
        }
        else {
            System.out.println("Sexo inválido.");
        }
    }

    public static void ex10() {

        /* 10. Crie um programa que declare uma variável int dia. Utilize switch para mostrar o dia da semana. */

        int dia = 5;
        switch (dia) {
            case 1:
                System.out.println("É domingo!");
                break;
            case 2:
                System.out.println("É segunda-feira!");
                break;
            case 3:
                System.out.println("É terça-feira!");
                break;
            case 4:
                System.out.println("É quarta-feira!");
                break;
            case 5:
                System.out.println("É quinta-feira!");
                break;
            case 6:
                System.out.println("É sexta-feira!");
                break;
            case 7:
                System.out.println("É sábado!");
                break;
            default:
                System.out.println("Dia inválido.");
                break;
        }
    }
}

