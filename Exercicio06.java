import java.util.Scanner;

public class Exercicio06 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double base, altura, area;

        System.out.print("Digite a base (cm): ");
        base = scanner.nextDouble();

        System.out.print("Digite a altura (cm): ");
        altura = scanner.nextDouble();

        area = base * altura;

        System.out.println("Área do retângulo: " + area + " cm²");

        scanner.close();
    }
}