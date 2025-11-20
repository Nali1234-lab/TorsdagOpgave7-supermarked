package supermarked.robot;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Kasseapparat {
    private VareManager vareManager;
    private static final double MOMS_SATS = 0.25;

    public Kasseapparat(VareManager vareManager) {
        this.vareManager = vareManager;
    }

    public void scanKurv(List<Vare> kurv) {
        Map<String, Integer> vareAntal = new HashMap<>();

        for (Vare vare : kurv) {
            String ean = vare.getEan();
            vareAntal.put(ean, vareAntal.getOrDefault(ean, 0) + 1);
        }

        udskrivKassebon(vareAntal);
    }

    private void udskrivKassebon(Map<String, Integer> vareAntal) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("                  KASSEBON");
        System.out.println("=".repeat(50));

        LocalDateTime nu = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        System.out.println("Dato: " + nu.format(formatter));
        System.out.println("=".repeat(50));
        System.out.println();

        double totalPris = 0.0;
        double totalBesparelse = 0.0;

        List<String> sorteredeEan = new ArrayList<>(vareAntal.keySet());
        sorteredeEan.sort((ean1, ean2) -> {
            Vare v1 = vareManager.hentVare(ean1);
            Vare v2 = vareManager.hentVare(ean2);
            return v1.getNavn().compareTo(v2.getNavn());
        });

        for (String ean : sorteredeEan) {
            int antal = vareAntal.get(ean);
            Vare vare = vareManager.hentVare(ean);

            if (vare == null) continue;

            boolean paaTilbud = vareManager.erPaaTilbud(ean);
            double normalpris = vare.getPris();
            double aktuelPris = normalpris;

            if (paaTilbud) {
                Vare tilbudsVare = vareManager.hentTilbudsVare(ean);
                aktuelPris = tilbudsVare.getPris();
            }

            System.out.println(vare.getNavn());

            if (antal > 1) {
                System.out.printf("  %d x %.2f kr", antal, aktuelPris);
                double linjePris = antal * aktuelPris;
                System.out.printf("%30.2f kr\n", linjePris);
                totalPris += linjePris;

                if (paaTilbud) {
                    double besparelse = antal * (normalpris - aktuelPris);
                    totalBesparelse += besparelse;
                    System.out.printf("  Tilbudsrabat (spar %.2f kr pr. stk.)", (normalpris - aktuelPris));
                    System.out.printf("%15.2f kr\n", -besparelse);
                }
            } else {
                System.out.printf("%40.2f kr\n", aktuelPris);
                totalPris += aktuelPris;

                if (paaTilbud) {
                    double besparelse = normalpris - aktuelPris;
                    totalBesparelse += besparelse;
                    System.out.printf("  Tilbudsrabat (før: %.2f kr)", normalpris);
                    System.out.printf("%19.2f kr\n", -besparelse);
                }
            }
            System.out.println();
        }

        System.out.println("-".repeat(50));
        System.out.printf("SUBTOTAL:%39.2f kr\n", totalPris);

        if (totalBesparelse > 0) {
            System.out.printf("DU SPAREDE I ALT:%31.2f kr\n", totalBesparelse);
        }

        double momsBeloeb = totalPris * MOMS_SATS / (1 + MOMS_SATS);
        System.out.printf("Heraf moms (25%%):%30.2f kr\n", momsBeloeb);

        System.out.println("=".repeat(50));
        System.out.printf("TOTAL AT BETALE:%30.2f kr\n", totalPris);
        System.out.println("=".repeat(50));
        System.out.println("\n          TAK FOR DIT KØBE!\n");
    }
}