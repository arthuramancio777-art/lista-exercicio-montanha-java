import java.util.Scanner;

public class Exercicio10 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double distancia, velocidade, tempoHoras;

        System.out.print("Distância (km): ");
        distancia = scanner.nextDouble();

        System.out.print("Velocidade média (km/h): ");
        velocidade = scanner.nextDouble();

        tempoHoras = distancia / velocidade;

        int horas = (int) tempoHoras;
        int minutos = (int) ((tempoHoras - horas) * 60);

        System.out.println("Tempo estimado: " + horas + " horas e " + minutos + " minutos");

        scanner.close();
    }
}