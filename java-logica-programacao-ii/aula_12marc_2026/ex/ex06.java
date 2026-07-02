package ex;

// 6. Declare uma variável idade e utilize if, else if e else para classificar:
// menor que 12 = criança; entre 12 e 17 = adolescente; 18 ou mais = adulto.

public class ex06 {
    public static void main(String[] args) {
        int idade = 57;
        if (idade < 12) {
            System.out.println("Criança!");
        }
        else if (idade == 12 || idade <= 17) {
            System.out.println("Adolescente.");
        }
        else {
            System.out.println("Adulto.");
        }
    }
}
