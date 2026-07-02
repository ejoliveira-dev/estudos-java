/* [EXERCÍCIOS SOBRE POO] */

 /* 1. Explique com suas palavras o que é Programação Orientada a Objetos (POO) e qual sua principal finalidade no desenvolvimento de sistemas.
 
 - R = é um paradigma, um jeito, um método utilizado para organizar sistemas se baseando na existencia de entidades chamadas de 'objeto. isso permite que haja um facilidade na organização, tornando sistemas mais escaláveis e fáceis de manter.

 */



 // ---

 /* 2. Qual a diferença entre classe e objeto? Dê um exemplo utilizando a classe Carro.
 
  - R = Classe é como um molde de algo e o objeto é esse algo pronto na vida real; enquanto a 'base' classe diz quais atributos e comportamentos um objeto originário dela deve ter, o objeto surge na prática com isso que foi estabelecido, mas de forma unitária, possuindo atributos individuais, podendo outros objetos originários da mesma classe terem as mesmas coisas que ele tem, mas de forma diferente. Um carro pode ser preto e outro ser branco, por exemplo, mas ambos tem cores.

 */



 // ---

 /* 3. Observe a classe abaixo:

public class Livro {

    String titulo;

    String autor;

    int paginas;

}
 
Identifique:

a) O nome da classe: R = livro.

b) Os atributos: R = titulo, autor, paginas.

c) O tipo de cada atributo: R = String, String e int.

 */



// ---

 /* 4. Crie uma classe chamada Funcionário com os seguintes atributos:

nome, cargo, salário,idade.

Apenas declare a classe e seus atributos.

R =

public class Funcionario {
    String nome;
    String cargo;
    int idade;
    double salario;

}

 */



 // ---

 /* 5. O que significa instanciar um objeto em Java? Explique também qual a função da palavra reservada new.

 R = Instanciar significa criar um objeto a partir de uma classe, criando um espaço na memória para si e recebendo valores padrão, para ficar pronto para ser utilizado; o termo 'new'é utilizado para a criação desse novo objeto.
 
 */



 // ---

 /* 6. Escreva o código para criar um objeto da classe Produto e atribuir os seguintes valores:

nome = "Notebook"

preco = 3500.00

quantidade = 8
 
R =

public class Produto {
    String nome = "Notebook";
    double preco = 3500.00;
    int quantidade = 8;


    public static void main(String[] args) {
        Produto produto1 = new Produto(); 

        produto1.nome = "Notebook";
        produto1.preco = 3500.00;
        produto1.quantidade = 8;
    }
}

 */



 // ---

 /* 7. Analise o código abaixo:

public class Animal {
    String nome;

    void emitirSom() {
        System.out.println("O animal fez um som.");
    }
}

Explique:

a) Qual é o atributo? R = nome.

b) Qual é o método? R = emitirSom().

c) Qual o comportamento esperado ao chamar emitirSom()? R = o sistema imprimir na tela "O animal fez um som.".
 
 */



 // ---

 /* 8. Crie uma classe chamada ContaBancaria com:

- atributo saldo do tipo double

- método depositar() que adicione 100 ao saldo e exiba a mensagem "Depósito realizado"
 
R = 

public class ContaBancaria {
    double saldo;

    void depositar() {
        saldo = saldo + 100;
        System.out.println("Depósito realizado.");
    }
}

 */



 // ---

 /* 9. Modifique o exercício anterior para que o método depositar() receba um parâmetro chamado valor, permitindo depositar qualquer quantia informada pelo usuário.
 
 R = 

public class ContaBancaria {
    double saldo;

    void depositar(double valor) {
        saldo = saldo + valor;
        System.out.println("Depósito realizado.");
    }
}

 */



 // ---

 /* 10. Crie uma classe chamada Aluno com:

- atributos: nome, idade e matrícula

- método apresentar() que exiba a mensagem:

- Meu nome é [nome do aluno]

- Depois, no método main, instancie um objeto, atribua valores e chame o método apresentar().
 
public class Aluno {
    String nome;
    int idade;
    String matricula; 

    void apresentar() {
        System.out.printf("Meu nome é  %s.", nome);
    }

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno(); 

        aluno1.nome = "Carol";
        aluno1.idade = 15;
        aluno1.matricula = "35609876";

        aluno1.apresentar();
    }
}

 */