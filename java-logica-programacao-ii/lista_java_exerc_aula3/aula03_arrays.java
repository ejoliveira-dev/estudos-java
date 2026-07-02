// [---- AULA 03 DE LPAII - ARRAYS ----]

/*  arranjo/array = uma estrutura de dados que armazena uma coleção de elementos de tal forma que cada um dos elementos possa ser identificado por, pelo menos, um índice ou uma chave. 

ou

uma estrutura de dados que armazena múltiplos valores do mesmo tipo em posições contíguas de memória.

cada valor é acessado por um índice numérico;

em JAVA, arrays são OBJETOS.*/

// *também é conhecida como: variável indexada, vetor (para arranjos unidimensionais) e matriz (para arranjos bidimensionais).



/* EXEMPLO:

IMAGINE UM CONJUNTO DE CAIXAS NUMERADAS, CADA UMA GUARDANDO UM VALOR. O NÚMERO DA CAIXA É O ÍNDICE, QUE AJUDA A FAZER UM ACESSO DIRETO E RÁPIDO.*/



/* Em vez de ter várias variáveis espalhadas, o array agrupa dados do mesmo tipo em uma única estrutura. Você cria uma única variável chamada "Nome" que, internamente, tem várias "gavetas" para guardar vários nomes diferentes de uma só vez. O mesmo acontece para a "Idade", ao contrário de como ocorre quando é usado variáveis simples que cada pedaço de informação precisa de sua própria variável. */



// arrays começam no índice 0.

// Acessar um índice inválido gera: "ArrayIndexOutOfBoundsException".

/* **** ACESSANDO ÍNDICES **** (2 formas):

int[] numeros;
int numeros[];*/ 



/*COISAS A LEMBRAR (exemplos):

int[] numeros = new int[5]; - isso cria um array com 5 posições.

int[] numeros = {10, 20, 30, 40, 50}; - aqui o tamanho é definido automaticamente.

System.out.println(numero[0]); - aqui pra mostrar o número do indice na tela.

for (int i = 0; i < numeros.length; i++) { - percorrendo com for
    System.out.printIn(numeros[i]);
} - .length = retorna o tamanho do array. 
 
for (int num : numeros) { - for each; nesse primeiro parenteses, basicamente criamos uma variável temporária para guardar um número de cada vez; o ":", significa "dentro de".
    System.out.printIn(num);
} 

System.out.printIn(numeros.length); - mostra quantas posições/indices existem.
*/



// [---- TIPOS DIFERENTES DE ARRAYS ----]

/*
String[] nomes = {"Ana", "João", "Clara"};
double[] notas = {7.5, 8.0, 9.2};
boolen[] status = {true, false, true}; */



// [LIMITAÇÕES DOS ARRAYS]

/*
- Tamanho fixo.
- Apenas um tipo de dado.
- Inserçôes/remover são custosas.
 */


/*  [QUANDO USAR ARRAYS]

- Tamanho conhecido.
- Performance é importante.
- Estrutura simples resolve. */


