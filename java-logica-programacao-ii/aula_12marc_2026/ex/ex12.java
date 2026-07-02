package ex;

// 12. Crie um programa que declare uma variável int opcao e utilize switch para simular um menu simples.

public class ex12 {
    public static void main(String[] args) {
        System.out.println("Por favor, para continuar escolha uma das opções a seguir: ");
        System.out.println("1. Novo arquivo. 2. Abrir arquivo. 3. Salvar. 4. Sair.");
        
        int opcao = 4;
        switch (opcao) {
            case 1:
                System.out.println("Abrindo novo arquivo...");
                break;
            case 2:
                System.out.println("Abrindo arquivo...");
                break;
            case 3:
                System.out.println("Salvando arquivo...");
                break;
            case 4:
                System.out.println("Saindo...");
                break;
            default:
                System.out.println("Opção inválida. Por favor, escolha novamente.");
                break;
        }
    }
}
