// ESTRUTURAS DE REPETIÇÃO.

/* Estruturas de repetição são estruturas que permitem a execução de uma ou mais instruções repetidamente até que uma condição não permita mais a execução deste conjunto de instruções. */
// Conhecidos como laços/loops.
// Permitem ao programador executar um bloco de instruções sem precisar reescrever as mesmas novamente.

/* [Tipos de Estruturas]
- while. (Enquanto, faça)
- do while. (Faça, enquanto)
- for. -> for (i/i = 0, inicialização da variável; condição/ex.: i < 10; incremento/decremento ou atualização da variável/i++)
- for each. ('para' simplificado)*/ 

// [Operadores de Incremento e Decremento]
/* - ++ = Adiciona 1;
- -- = Subtrai 1;

- variável + 1; (soma simples)

- Variável++; (variável pós incremento; primeiro usa o valor atual da variável e depois adiciona 1)

- ++Variável; (pré incremento; primeiro adiciona 1 e depois usa o valor atualizado)
*/

// [While]
// - utilizada quando se deseja executar um bloco de código enquanto uma determinada condição for verdadeira. 
// - antes de cada execução, o programa verifica se a condição estabelecida ainda é verdadeira, até que seja falsa e o laço se encerre.
// - existe a possibilidade de o bloco de instruções não ser executado nenhuma vez, caso a condição já seja falsa na primeira verificação.
// - usada quando não se sabe exatamente quantas vezes uma repetição deverá ocorrer.

public class aula02nota {
    public static void main(String[] args) {
        int contador = 1;
        while (contador <= 5) {
            System.out.println("Valor: " + contador);
            contador ++;
        }

    }
}

class aula02nota2 {
    public static void main(String[] args) {
        int num = 0;
        while (num <= 12) { // se aqui for < 13 a condição não ficará satisfeita e não mostrará nada.
            System.err.printf("O número agora é %d.\n", num);
            num++;
        }
    }
}

// [Do While] 
// primeiro faça, depois 'considere'.
// - utilizada quando se deseja executar um bloco de instruções pelo menos uma vez, independentemente da condição ser verdadeira ou falsa.
// - a verificação da condição ocorre após a execução do bloco de código.
// - Caso a condição seja verdadeira, o bloco será executado novamente. Caso seja falsa, o laço é encerrado.
// - muito utilizado em situações em que é necessário executar umaação inicial antes de verificar a condição, como em menus de programas, leitura de dadosou validação de informações.

class aula02nota3 {
    public static void main(String[] args) {
        int contador = 13; // valor inicial
        do  {
            System.out.println("O número é: " + contador);
            contador++; // incremento
        }
        while (contador < 13); // condição
    }
}

// while e do while tem o valor inicial, a condição e o incremento.

// [For]
// possui inicialização, condição e incremento.
// - utilizada quando o programador já sabe previamentequantas vezes um bloco de código deverá ser executado. 
// - organiza em um único comando três elementosimportantes do laço: inicialização da variável de controle, condição de repetição e atualização da variável.
// - muito utilizado em situações que envolvem contagem, percorrer listas, vetores ou executar um bloco de código um número definido de vezes, tornando o código mais organizado e fácil de entender.


class aula02nota4 {
    public static void main(String[] args) {
        for (int i = 50; i >= 0; i--) { // decremento
            System.out.printf("%d.\n", i);
        }
    } 
}

class aula02nota5 {
    public static void main(String[] args) {
        for (int i = 50; i >= 0; i = i - 2) { // decremento
            System.out.printf("%d.\n", i);
        }
    } 
}

/* [For each] */
// - utilizada para percorrer automaticamente todos os elementos de uma coleção de dados, como vetores (arrays), listas ou outras estruturas de dados. array = vetor.
// - não exige o controle manual de um índice ou contador, tornando o código mais simples e fácil de ler.

// - a repetição ocorre para cada elemento existente na estrutura de dados, executando o bloco de instruções uma vez para cada item. O programador apenas define uma variável que representará temporariamente cada elemento durante a iteração.

// - muito utilizado quando o objetivo é apenas acessar ou processar os elementos de uma coleção, sem a necessidade de manipular diretamente a posição de cada item dentro da estrutura.

// int [] num -> criando variável do tipo array.

class aula02nota6 {
    public static void main(String[] args) {
    int [] gaveta = {9, 3, 4, 5, 8}; // isso é um array.
    for (int valores: gaveta) {
         System.out.println("O valor da gaveta é: " + valores);
        }  
    }
} 
