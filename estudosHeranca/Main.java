package estudosHeranca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Carro c1 = new Carro();
        Patinete p1 = new Patinete();

        c1.setIgnicaoLigada(false);
        c1.setPrecisaCnh(true);
        c1.setTipoMotor("Gasolina");
        c1.setQuantiaRodas(4);
        c1.setNome("Uno bola");

        p1.setNome("xiaomi 3");
        p1.setQuantiaRodas(2);
        p1.setPrecisaCnh(false);
        p1.setKmMedia(20);
        p1.setWatts(500);

        c1.precisaCnh();
        c1.mostrarDados();
        System.out.println("---------------------------");
        p1.precisaCnh();
        p1.mostrarDados();

    }
}
