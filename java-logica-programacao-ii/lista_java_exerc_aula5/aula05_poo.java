// [---- AULA 05 DE LPAII - ORIENTAÇÃO À OBJETOS ----]

// POO (Programação Orientada a Objetos): paradigma de desenvolvimento que organiza o sistema em torno de entidades chamadas 'objetos';
// - permite criar sistemas mais organizadors, reutilizáveis, escaláveis e fáceis de manter.



// Objetos = representam elementos do mundo real e possuem características (atributos) e comportamentos (métodos).
// - Instância de uma classe. Se ela é a planta, o objeto é a aplicação real;

/* Ex.: Um carro possui cor (vermelho) e também realiza ações (ligar). Na programação, isso pode ser representado por meio de classe e objetos. 

Ex.: meuCarro, carroDaMaria, carroDaEmpresa. -> todos pertencem a mesma classe, mas cada um possui seus próprios valores.
*/ 

/* 
public class Principal {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno(); -> aluno1 é um objeto, e aqui se cria essa instância.

        aluno1.nome = "Carlos";
        aluno1.idade = 20;
        aluno1.matricula ="2025001";
        aluno1.estudar();
    }
}
*/

// -- obs.: instanciar significar criar um objeto a partir de uma classe.
// -- quando um objeto é instanciado, espaço na memória é reservado, os atributos recebem valores padrão, o objeto passa a existir e pode ser utilizado.



/*---*/ 



// Classe = modelo, estrutura ou projeto que define como um objeto será criado.
// -- Descreve quais atributos e métodos aquele objeto possuirá, mas ainda não representa algo real em execução. Tipo uma planta de casa, que define como a casa será. mas ainda não é a casa construída. Serve como base para a criação dos objetos.

/* Ex.: Uma classe Aluno pode definir: nome, idade, matrícula (atributos), e também se comportar de certas maneiras: estudar() ou apresentarTrabalho() (métodos).

public class Aluno {
    String nome;
    int idade;
    String matricula;

    void estudar() {
    System.out.println("O aluno está estudando.");
    }
}
 */ 



/*---*/ 



// - [ATRIBUTOS]: variáveis declaradas dentro da classe; características ou propriedades de um objeto.


// - [MÉTODOS]: ações ou comportamentos que a classe pode executar;  representam aquilo que o objeto faz; métodos ajudam a organizar as funcionalidades do sistema.
// -> Os métodos podem receber informações chamadas parâmetros. Esses parâmetros tornam o método mais flexível.
