package ex;

// 11. Crie um programa que declare uma variável int mes e utilize switch para mostrar o nome do mês correspondente.

public class ex11 {
    public static void main(String[] args) {
        int mes = 8;
        switch (mes) {
            case 1:
                System.out.println("Estamos no mês de janeiro.");
                break;
            case 2:
                System.out.println("Estamos no mês de feveiro.");
                break;
            case 3:
                System.out.println("Estamos no mês de março.");
                break;
            case 4:
                System.out.println("Estamos no mês de abril.");
                break;
            case 5:
                System.out.println("Estamos no mês de maio.");
                break;
            case 6:
                System.out.println("Estamos no mês de junho.");
                break;
            case 7:
                System.out.println("Estamos no mês de julho.");
                break;
            case 8:
                System.out.println("Estamos no mês de agosto.");
                break;
            case 9:
                System.out.println("Estamos no mês de setembro.");
                break;
            case 10:
                System.out.println("Estamos no mês de outubro.");
                break;
            case 11:
                System.out.println("Estamos no mês de novembro.");
                break;
            case 12:
                System.out.println("Estamos no mês de dezembro.");
                break;
            default:
                System.out.println("Mês inválido.");
                break;
        }
    }
}
