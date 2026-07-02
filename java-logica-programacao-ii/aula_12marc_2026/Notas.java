// [AULA 1 - LÓGICA DE PROGRAMAÇÃO E ALGORITMOS]

/* Variáveis = objetos (uma posição geralmente localizada na memória) capazes de reter e representar um valor ou expressão; 

// --- Operadores Lógicos ---
// Exemplos de uso:

// - if idade >= 18: pode entrar.
// - if nota >= 7: aprovado.
// - if chave == fechadura: consegue abrir.
// - if nota_aluno >= 7 && faltas_alunos < 10: aprovado.
// - if joao || carlos: ir à festa.
// - !estudo: não estudo.

// ESTRUTURA IF: usada para executar um bloco de código apenas se uma condição for verdadeira.
// Em Java, a condição dentro do if deve resultar em um valor booleano (true or false).

// dentro da classe só podem existir variáveis (atributos), métodos e construtores, e códigos executáveis (tipo if, for ou while) precisam estar dentro de um método.

public class Notas { // classe.
     public static void main(String[] args) { // método.
         int idade = 18;
         if (idade >= 18) {
            System.out.println("Maior de idade.");
        }
    }
}

// public = esse método está aberto para o sistema usar.
// static = esse método pode ser usado sem criar um objeto; ele pertence à classe.
// void = esse método não retorna nada.
// main = nome do método; "comece a executar o programa aqui."
// String[] args = serve p/ receber argumentos da linha do comando; 'args' é um array de Strings.

// ESTRUTURA ELSE: usada quando queremos executar um código alternativo caso a condição do if seja falsa.

class Notas2 { // colocando a classe assim, mas é só pra TESTE! fora isso, não use assim.
     public static void main(String[] args) { 
        int temperatura = 20;
        if (temperatura > 25) {
            System.out.println("Está quente.");
        } 

        else {
            System.out.println("Não está quente");
        }
    }
}

//  ESTRUTURA ELSE IF: usada quando existem várias condições possíveis, para permitir o teste de múltiplas condições em sequência.

class Notas3 { // colocando a classe assim, mas é só pra TESTE! fora isso, não use assim.
     public static void main(String[] args) { 
        int nota = 75;
        if (nota >= 90) {
            System.out.println("Excelente!");
        } 
        else if (nota >= 70) {
            System.out.println("Aprovado.");
        }
        else if (nota >= 50) {
            System.out.println("Recuperação.");
        }
        else {
            System.out.println("Reprovado.");
        }
    }
}

// [EXEMPLO PRÁTICO COM IF, ELSE IF E ELSE.]
// Exemplo simples simulando verificação de número positivo, negativo ou zero.
/* Importante:
- if pode aparecer sozinho.
- else é opcional.
- else if pode aparecer várias vezes.
- apenas um bloco será executado.*/

class Notas4 {
    public static void main(String[] args) {
        int num = -5;
        if (num > 0) {
            System.out.println("Número positivo!");
        }
        else if (num < 0) {
            System.out.println("Número negativo!");
        }
        else {
            System.out.println("O número é zero.");
        }
    }
}

// ESTRUTURA SWITCH: estrutura de controle de fluxo usada para tomar decisões com base no valor de uma variável ou expressão.
// - Alternativa mais organizada ao uso de vários if e else if quando se deseja comparar uma mesma variável com diferentes valores possíveis.

/* [Características importantes] 
- A expressão é avaliada uma única vez.
- Cada 'case' representa um valor possível.
- O comando 'break' evita que o programa continue executando os próximos casos.
- 'default' é executado quando nenhum case corresponde.*/

/* Est. básica:

switch (expressao) {
    case valor 1:
        // código executado se expressao == valor1
        break;
    case valor 2:
        // código executado se expressao == valor2
        break;
    case valor 3:
        // código executado se expressao == valor3
        break;
    default:
        // código executado se nhum caso for atendido.
}
*/

// [EXEMPLO PRÁTICO COM SWITCH.]
// Exemplo simples usando switch para identificar um dia da semana.
// O valor da variável dia é analisado, o switch procura um case correspondente e quando encontra (nesse caso, no case 3), executa o código.
// o break encerra o bloco switch.

class Nota5 {
    public static void main(String[] args) {
        int dia = 3;
        switch (dia) {
            case 1:
                System.out.println("Domingo.");
                break;
            case 2:
                System.out.println("Segunda-feira.");
                break;
            case 3:
                System.out.println("Terça-feira.");
                break;
            case 4:
                System.out.println("Quarta-feira.");
                break;
            default:
                System.out.println("Dia Inválido.");
        }
    }
}

// Se o 'break' não for usado, o programa continuará executando os próximos casos.
// Isso porque o Java executa os casos em sequência após o primeiro que corresponde.

// O 'default' funciona como um caso padrão, semelhante ao else no if.