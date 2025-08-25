import java.util.Scanner;

public class Graus{
    public static void main(String[] args) {
        double Celcius;
        double Fahrenheit;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a temperatura em C°: ");
        Celcius = scanner.nextDouble();

        Fahrenheit = Celcius * 1.8 + 32;

        System.out.println("A temperatura em fahrenheit é: " + Fahrenheit);

        scanner.close();
    }
}