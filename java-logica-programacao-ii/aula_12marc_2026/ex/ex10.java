package ex;

// 10. Crie um programa que declare uma variável int dia. Utilize switch para mostrar o dia da semana.

public class ex10 {
    public static void main(String[] args) {
        int dia = 5;
        switch (dia) {
            case 1:
                System.out.println("É domingo!");
                break;
            case 2:
                System.out.println("É segunda-feira!");
                break;
            case 3:
                System.out.println("É terça-feira!");
                break;
            case 4:
                System.out.println("É quarta-feira!");
                break;
            case 5:
                System.out.println("É quinta-feira!");
                break;
            case 6:
                System.out.println("É sexta-feira!");
                break;
            case 7:
                System.out.println("É sábado!");
                break;
            default:
                System.out.println("Dia inválido.");
                break;
        }
    }
}
