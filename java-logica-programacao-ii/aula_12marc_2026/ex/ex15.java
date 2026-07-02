package ex;

// 15. Crie um programa que declare uma variável int idade. Utilize if, else if e else para classsificar as idades.

public class ex15 {
    public static void main(String[] args) {
        int idade = 62;
        if (idade >= 0 && idade < 12) {
            System.out.println("Isso é uma criança!");
        }
        else if (idade >= 13 && idade < 17) {
            System.out.println("Isso é um adolescente!");
        }
        else if (idade >=18 && idade < 59) {
            System.out.println("Isso é uma adulto!");
        }
        else if (idade > 60) {
            System.out.println("Isso é um idoso!");
        }
        else {
            System.out.println("Idade inválida.");
        }
    }
}
