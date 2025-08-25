import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out. print("Digite sua idade: ");
        int idade = scanner.nextInt();

        System.out.print("Sua senha está cadastrada? (true/false): ");
        boolean senhaValida = scanner.nextBoolean();

        if (senhaValida && idade >= 18) {
            System.out.println("✅ Acesso permitido.");
        } else {
            System.out.println("❌ Acesso negado.");
        }

        scanner.close();
    }


}
