// [---- AULA 07 DE LPAII - HERANÇA, POLIMORFISMO, CLASSES ABSTRATAS E INTERFACES EM JAVA ----]



// [ HERANÇA ]



// Herança = quando uma classe filha herda atributos e métodos de uma classe pai.
// Em Java usamos 'extends'.
// Serve para reaproveitar código, evitar repetição e facilitar manutenção.

// Ex.: Cachorro é um Animal, então Cachorro pode herdar de Animal.

/*
class Animal {
    String nome;

    public void comer() {
        System.out.println("Comendo...");
    }
}

class Cachorro extends Animal {
    public void latir() {
        System.out.println("Au Au!");
    }
}
*/

// Uso:
/*
Cachorro dog = new Cachorro();
dog.nome = "Rex";
dog.comer(); // método herdado
dog.latir(); // método próprio
*/


// * protected


// protected = permite acesso dentro da própria classe e também nas classes filhas.
// É tipo um meio-termo entre private e public.

/*
class Animal {
    protected String nome;
}

class Cachorro extends Animal {
    public void mostrarNome() {
        System.out.println(nome);
    }
}
*/


// ! cuidado.

// Herança só deve ser usada quando existir relação de "é um(a)".
// Certo: Cachorro é um Animal.
// Certo: Gato é um Animal.
// Errado: Motor é um Carro. Motor faz parte do carro, mas não é um carro.



// [ POLIMORFISMO ]



// Polimorfismo = "muitas formas".
// Um mesmo método pode ter comportamentos diferentes dependendo do objeto.

/*
class Animal {
    public void emitirSom() {
        System.out.println("Som genérico");
    }
}

class Cachorro extends Animal {
    @Override
    public void emitirSom() {
        System.out.println("Au Au!");
    }
}

class Gato extends Animal {
    @Override
    public void emitirSom() {
        System.out.println("Miau!");
    }
}
*/

// Uso:
/*
Animal a1 = new Cachorro();
Animal a2 = new Gato();

a1.emitirSom(); // Au Au!
a2.emitirSom(); // Miau!
*/

// Mesmo sendo do tipo Animal, cada objeto mantém seu comportamento específico.


// [ @Override ]

// @Override indica que um método da classe pai está sendo reescrito na classe filha.
// Ajuda a evitar erro besta, que infelizmente é uma instituição na programação.



// [ CLASSE ABSTRATA ]



// Classe abstrata = classe que serve como modelo.
// Não pode ser instanciada diretamente.
// Pode ter métodos normais e métodos abstratos.

/*
abstract class Animal {
    public void dormir() {
        System.out.println("Dormindo...");
    }

    public abstract void emitirSom();
}

class Cachorro extends Animal {
    @Override
    public void emitirSom() {
        System.out.println("Au Au!");
    }
}
*/

// Isso daria erro:
/*
Animal a = new Animal();
*/

// A classe filha é obrigada a implementar o método abstrato.



// [ INTERFACE ]

// Interface = contrato.
// Ela diz o que a classe deve fazer, mas não como fazer.
// Para usar interface, usamos implements.

/*
interface Voador {
    void voar();
}

class Passaro implements Voador {
    @Override
    public void voar() {
        System.out.println("Voando...");
    }
}
*/


// * EXTENDS x IMPLEMENTS 

// extends = herança.
// Relação de "é um(a)".
// Ex.: Cachorro extends Animal.

// implements = interface.
// Relação de "é capaz de".
// Ex.: Passaro implements Voador.

// Java não permite herdar várias classes ao mesmo tempo,
// mas permite implementar várias interfaces.

/*
interface Nadador {
    void nadar();
}

interface Corredor {
    void correr();
}

class Atleta implements Nadador, Corredor {
    public void nadar() {
        System.out.println("Nadando...");
    }

    public void correr() {
        System.out.println("Correndo...");
    }
}
*/



// [XXXXXXXXX]



// Encapsulamento: protege os dados.
// Herança: reaproveita código com extends.
// protected: permite acesso nas classes filhas.
// Polimorfismo: mesmo método, comportamentos diferentes.
// Classe abstrata: modelo que não pode ser instanciado.
// Interface: contrato que a classe deve cumprir.
// extends: "é um(a)".
// implements: "é capaz de".