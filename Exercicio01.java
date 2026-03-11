import java.util.Scanner;

public class Exercicio01 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double num1; 
        double num2;

        System.out.println("Digite o primeiro número");
        num1 = scanner .nextDouble();

        System.out.println("Digite o segundo número");
        num2 = scanner .nextDouble();

        double soma = num1 + num2;
        double sub = num1 - num2;
        double mult = num1 * num2;
        double div = num1 / num2;

         System.out.println("Adição: " + soma);
         System.out.println("Subtração: " + sub);
         System.out.println("Multiplicação: " + mult );
         System.out.println("Divisão: " + div);


    
        scanner.close();
    }
}