package supermarked.robot;

import supermarked.robot.VareManager;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        VareManager vareManager = new VareManager();
        vareManager.indlaesVarer("data/varer.csv");

        vareManager.indlaesTilbud("data/tilbud.csv");


        Kasseapparat kasse = new Kasseapparat(vareManager);
        Robot robot = new Robot(vareManager.getAlleVarer());

        List<Vare> kurv = robot.fyldKurv();

        System.out.println("\n=== KUNDENS KURV ===");
        System.out.println("Antal varer i kurv: " + kurv.size());
        System.out.println("Scanning varer...\n");
        kasse.scanKurv(kurv);
    }
}