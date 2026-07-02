package ex;

// 9. Crie um programa que declare uma variável char sexo e utilize if/else.

public class ex09 {
    public static void main(String[] args) {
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
}
