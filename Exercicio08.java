import java.util.Scanner;

public class Exercicio08 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double celsius, fahrenheit, kelvin;

        System.out.print("Digite a temperatura em Celsius: ");
        celsius = scanner.nextDouble();

        fahrenheit = (celsius * 9.0/5) + 32;
        kelvin = celsius + 273.15;

        System.out.println("Fahrenheit: " + fahrenheit + " °F");
        System.out.println("Kelvin: " + kelvin + " K");

        scanner.close();
    }
}