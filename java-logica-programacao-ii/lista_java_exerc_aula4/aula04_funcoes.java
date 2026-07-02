// [---- AULA 04 DE LPAII - FUNÇÕES ----]

// Função: Pedaço de código que faz alguma tarefa específica e pode ser chamado de qualquer parte do programa quantas vezes desejarmos.
// ou, em Java, MÉTODO.
// Funções são como essas caixas. Elas servem para "esconder" a complexidade e os detalhes de um monte de passos ou itens sob um único rótulo simples.
// Ajudam a evitar repetição, organizar o código e facilitar manutenção.


// UTILIZAÇÃO:
// - Torna mais fácil o ato de procurar erros, já que para achar uma certa ação do programa, basta buscar a função correspondente (clareza de código).
// - Com elas, conseguimos chamar uma mesma função diversas vezes, acabando por não precisarmos repetir todo o código ou ter dificuldades de corrigir um mesmo problema diversas vezes (reutilização).
// - Uma função é independente do código que a chamou. Ela pode modificar variáveis globais ou ponteiros (uma variável que não guarda um dado final (como um número ou um texto), mas sim a localização exata na memória de onde um dado está guardado), mas se limita aos dados fornecidos pela chamada de função.

/* EXEMPLO:

Uma função agrupa várias linhas de código (comandos) dentro de um único "bloco" com um nome. Se você precisar que seu programa execute esses 9 passos em partes diferentes do código, você não vai digitar os 9 passos repetidas vezes. Você cria uma função chamada executarRotina() e, toda vez que precisar, apenas "chama" esse nome. O computador vai lá dentro e executa todos os passos na ordem. Isso traz organização e reutilização de código.

EXEMPLO²:

Temos uma caixa chamada Mala de viagem contendo calça, camisa, sabonete, etc. Enquanto a "Rotina" agrupa ações (verbos), a "Mala" agrupa dados (substantivos/variáveis). Quando você começa a usar funções mais avançadas, você precisa enviar dados para dentro delas (os famosos parâmetros). Em vez de enviar 10 variáveis soltas para uma função, você pode agrupar esses dados em uma estrutura só (como um Array ou um Objeto, que funcionam como a "mala") e enviar essa mala inteira de uma vez só para a função trabalhar.

*/

// [PROCEDIMENTOS]
// - A diferença dos procedimentos para as funções é que os procedimentos não retornam resultado.

// [PARÂMETROS]
// - Tanto as funções quanto os procedimentos podem ou não receberem parâmetros.

/* [*ESTRUTURA DE UM MÉTODO*] 
 
tipoRetorno nomeMetodo(parâmetros) {
    //código
}

int somar(int a, int b) {
    return a+b;
}
*/

/* Os métodos podem ser classificados em 4 tipos:

• Sem retorno e sem parâmetro
    
  void mensagem() {
    System.out.println("Olá, mundo!");
  }

  ele apenas executa a ação.

  public static void main(String[] args) { -- chamando o método
    mensagem();
  }

• Sem retorno e com parâmetro

  void mostrarNome(String nome) {
    System.out.println("Nome: " + nome);
  }

  mostrarNome("Jorge") -- Recebe dados, mas não retorna nada

• Com retorno e sem parâmetro

    int gerarNumero() { -- retorna um valor, mas não recebe dados
        return 10;
    }

    int numero = gerarNumero();
    System.out.println(numero);

• Com retorno e com parâmetro (MÉTODO COMPLETO)

    int somar(int a, int b) { -- retorna dados e resultado
        return a + b;
    }
    
    int resultado = somar(5, 3);
    System.out.println(resultado);
*/

// RETURN = encerra o método e retorna um valor, obrigatório em métodos com retorno.

// ERRO COMUM!!!
/*  int somar(int a, int b) {
        //falta return -- ISSO GERA ERRO DE COMPILAÇÃO
    } 
 */

/* QUANDO USAR 'VOID'?

- QUANDO NÃO PRECISAMOS RETORNAR NADA:

    void imprimir() {
        System.out.println("Executando...");
    }
*/

// Boas práticas:
// - Nome claro (ex: calcularMedia).
// - Evitar métodos muito grandes.
// - Reutilizar sempre que possível.
