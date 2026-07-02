// [---- AULA 06 DE LPAII - CONSTRUTORES E ENCAPSULAMENTO ----]

// Dois conceitos extremamente importantes em POO e que o tornam + seguros, organizado, reutilizável e profissional:



// [ CONSTRUTORES]



// - Construtores = responsáveis pela criação e inicialização dos objetos.
// Método especial utilizado para inicializar objetos e que é executado automaticamente quando um objeto é criado.

// - mesmo nome da classe;
// - não possui tipo de retorno;
// - chamado pelo 'new';

// Ex.: quando um carro é fabricado, ele já recebe informações iniciais como modelo, cor e ano. o contrutor que realiza essa configuração inicial.

/*
public class Pessoa {
    Pessoa() { -> pessoa é o construtor.
        System.out.println("Objeto criado.");
    }
}
*/

/*
public class Principal {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa(); -> ao utilizar o 'new Pessoa()' o construtor é chamado automaticamente.
    }
} > saída = Objeto criado.
*/

/* -> os construtores também podem receber parâmetros, o que permite a criação de objetos já inicializados com valores específicos.


public class Aluno { -> criando o construtor.
    String nome;
    int idade;
    Aluno(String n, int i) {
        nome = n;
        idade = i;
    }
}

public class Principal { -> utilizando o construtor com parametros.
    public static void main(String[] args) {
        Aluno a1 = new Aluno("Carlos", 20);
        System.out.println(a1.nome);
        System.out.println(a1.idade);
    }
}   -> saída = Carlos
                20

*/

// Construtor padrão = Quando nenhum construtor é criado, o Java fornece automaticamente um construtor vazio.

/*
public class Produto {
    Produto() {
    }
}
*/

// Uma classe pode possuir vários construtores diferentes, isso é chamado de sobrecarga de construtores; isso pode deixar com que a classe possa ser inicializada de diferentes maneiras.

// A palavra-chave 'this' representa o próprio objeto atual. Ela é muito utilizada para diferenciar atributos de parâmetros.

/*
public class Pessoa {
    String nome;
    Pessoa(String nome) {
        this.nome = nome; -> // atributo da classe recebe o valor do parâmetro
    }
}
*/



// [ ENCAPSULAMENTO ]


 
// - Encapsulamento = utilizado para proteger os dados e controlar o acesso às informações da classe.
// Tem como objetivo proteger os atributos contra alterações indevidas. Os atributos, na prática, se tornam 'private' e o acesso ocorre por métodos públicos, isso aumenta a segurança, controle e organização.

/*
public class Conta { -> sem encapsulamento.
    double saldo;
}

Conta c1 = new Conta(); -> uso.
c1.saldo = -5000;

o problema = O sistema permite valores inválidos, pois o atributo está totalmente exposto.
*/

// se antes do 'double' utilizássemos o modificador 'private', seria impedido o acesso direto aos atributos e então o atributo saldo só poderia ser acessado dentro da própria classe.

// Para acessar atributos privados:
// - get = retorna o valor; - set = altera valor;

/*
public class Conta { -> EXEMPLO.
    private double saldo;

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }
}
*/

/*
public class Principal { -> USO DE GET E SET.
    public static void main(String[] args) {
        Conta c1 = new Conta();

        c1.setSaldo(1000);

        System.out.println(c1.getSaldo());
    }
}
Saída:
1000.0
*/

/*
public class Conta { -> ENCAPSULAMENTO COM VALIDAÇÃO.  
    private double saldo;

    public void setSaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            System.out.println("Valor inválido.");
        }
    }

    public double getSaldo() {
        return saldo;
    }
}
*/

// [BENEFICIOS DO ENCAPSULAMENTO]
// - protege os dados;
// - aumenta a segurança;
// - permite validar informações;
// - reduz erros;
// - facilita a manutenção;
// - melhora a organização do código.


// [ XXXXXXXXXX ]

// [ MASHUP ]

/*
public class Produto {
    private String nome;
    private double preco;

    Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}

public class Principal {
    public static void main(String[] args) {
        Produto p1 = new Produto("Notebook", 3500);

        System.out.println(p1.getNome());
        System.out.println(p1.getPreco());
    }
}
*/

// Um construtor não usa void.
// Mesmo que ele não retorne nada, não se escreve tipo de retorno.
// Correto: Pessoa()
// Errado: void Pessoa()