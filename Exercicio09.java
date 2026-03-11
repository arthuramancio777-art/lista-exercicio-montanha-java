import java.util.Scanner;

public class Exercicio09 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double preco, pago, troco;

        System.out.print("Preço do produto: ");
        preco = scanner.nextDouble();

        System.out.print("Valor pago: ");
        pago = scanner.nextDouble();

        troco = pago - preco;

        System.out.println("Troco: R$ " + troco);

        scanner.close();
    }
}