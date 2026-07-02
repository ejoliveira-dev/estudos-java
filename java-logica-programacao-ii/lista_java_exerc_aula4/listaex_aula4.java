public class listaex_aula4 {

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
    
    // -----------------------------------

    public static void mensagem() {
        System.out.println("Seja bem-vindo ao sistema!");
    }

    public static void ex1() {
        
        /* 1. Crie um método chamado mensagem() que não receba parâmetros e não retorne valor. Esse método deve exibir na tela a mensagem: "Seja bem-vindo ao sistema!" */

        mensagem();

    }

    // -----------------------------------

    public static void mostrarIdade(int idade) {
        System.out.println("Sua idade é: " + idade);
    }

    public static void ex2() {
        
        /* 2. Crie um método chamado mostrarIdade(int idade) que receba uma idade como parâmetro e exiba na tela: "Sua idade é: X"

        Exemplo:

        Se o valor for 25, a saída deve ser: Sua idade é: 25 */

        mostrarIdade(25);

    }

    // -----------------------------------

    public static int gerarAnoAtual() {
        return 2026;
    }

    public static void ex3() {
        
        /* 3. Crie um método chamado gerarAnoAtual() que não receba parâmetros, mas retorne o número 2026. Depois, no método main(), armazene esse valor em uma variável e imprima o resultado.*/

        int ano = gerarAnoAtual();

        System.out.println("O ano retornado foi: " + ano);
    }

    // -----------------------------------

    public static int somar(int a, int b) {
        return a + b;
    }

    public static void ex4() {
        
        /* 4. Crie um método chamado somar(int a, int b) que receba dois números inteiros e retorne a soma deles. Depois, chame esse método passando os valores 10 e 15.*/

        System.out.println(somar(10, 15));
    }

    // -----------------------------------

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static void ex5() {
        
        /* 5. Crie um método chamado multiplicar(double a, double b) que retorne a multiplicação de dois números decimais. Teste o método com os valores 4.5 e 2.0.*/

        double resultado = multiplicar(4.5, 2.0);
        System.out.println("O resultado é: " + resultado);
    }

    // -----------------------------------

    public static void verificarPar(int numero) {
        if (numero % 2 == 0) {
            System.out.println("Número par.");
        }
    }

    public static void ex6() {
        
        /* 6. Crie um método chamado verificarPar(int numero) que receba um número inteiro e exiba se ele é par ou ímpar.

        Exemplo:

        Entrada: 8.
        Saída: Número par.*/

        verificarPar(8);
        
    }

    // -----------------------------------

    public static double calcularMedia(double n1, double n2) {
        return (n1 + n2)/2;
    }

    public static void ex7() {
        
        /* 7. Crie um método chamado calcularMedia(double n1, double n2) que receba duas notas e retorne a média entre elas. Depois, exiba o resultado no main().*/
         
        double media = calcularMedia(7.0, 4.0);
        System.out.println(media);
    }

    // -----------------------------------

    public static void saudacaoPersonalizada(String nome) {
        System.out.printf("Olá, %s, seja bem-vindo(a)!", nome);
    }

    public static void ex8() {
        
        /* 8. Crie um método chamado saudacaoPersonalizada(String nome) que receba o nome de uma pessoa e exiba: "Olá, [nome], seja bem-vindo!"

        Exemplo:
        Entrada: "Maria"*/

        saudacaoPersonalizada("Maria");
    }

    // -----------------------------------

    public static void ex9() {
        
        /* 9. Analise o código abaixo e explique qual é o erro:

        int subtrair(int a, int b) {
        int resultado = a - b;
        }

        Explique por que esse código gera erro de compilação.*/

        // RESPOSTA: o código deveria estar retornando algo, já que não está sendo usado o método void, então o certo dentro das chaves seria colocar: return a - b;. Também poderiamos apenas retornar a própria variável: return resultado;
    }

    // -----------------------------------
    
    public static void titulo() {
        System.out.println("\nCalculadora Simples");
    }

    public static int dividir(int a, int b) {
        return a / b;
    }

    public static void ex10() {
        
        /* 10. Crie um programa com dois métodos: static void titulo() → exibe: "Calculadora Simples" e static int dividir(int a, int b) → retorna a divisão entre dois números.

        No main(), chame os dois métodos e exiba o resultado da divisão de 20 ÷ 4.*/

        titulo();
        int resultado = dividir(20, 4);
        System.out.println(resultado);
    }
  
}
   

