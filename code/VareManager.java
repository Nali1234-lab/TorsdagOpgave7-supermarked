package supermarked.robot;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public class VareManager {
    private Map<String, Vare> alleVarer;
    private Map<String, Vare> tilbudsVarer;

    public VareManager() {
        alleVarer = new HashMap<>();
        tilbudsVarer = new HashMap<>();
    }

    public void indlaesVarer(String filnavn) {
        try (BufferedReader br = new BufferedReader(new FileReader(filnavn))) {
            String linje = br.readLine(); // Skip header

            while ((linje = br.readLine()) != null) {
                String[] dele = linje.split(";");

                if (dele.length >= 7) {
                    try {
                        String ean = dele[0].trim();
                        String navn = dele[1].trim();
                        LocalDate dato = parseDato(dele[2].trim());
                        double pris = Double.parseDouble(dele[3].trim());

                        int antal = 1; // Standardværdi
                        try {
                            antal = Integer.parseInt(dele[5].trim());
                        } catch (NumberFormatException e) {
                            // Hvis det ikke er et tal, brug standardværdi 1
                        }

                        String enhed = dele[6].trim();
                        Vare vare = new Vare(ean, navn, dato, pris, antal, enhed);
                        alleVarer.put(ean, vare);

                    } catch (Exception e) {
                        // Ignorer fejl i enkeltlinjer
                    }
                }
            }
            System.out.println("Indlæste " + alleVarer.size() + " varer fra " + filnavn);
        } catch (IOException e) {
            System.err.println("Fejl ved indlæsning af " + filnavn + ": " + e.getMessage());
        }
    }

    public void indlaesTilbud(String filnavn) {
        try (BufferedReader br = new BufferedReader(new FileReader(filnavn))) {
            String linje = br.readLine(); // Skip header

            while ((linje = br.readLine()) != null) {
                String[] dele = linje.split(";");

                if (dele.length >= 7) {
                    try {
                        String ean = dele[0].trim();
                        String navn = dele[1].trim();
                        LocalDate dato = parseDato(dele[2].trim());
                        double pris = Double.parseDouble(dele[3].trim());

                        int antal = 1; // Standardværdi
                        try {
                            antal = Integer.parseInt(dele[5].trim());
                        } catch (NumberFormatException e) {
                            // Hvis det ikke er et tal, brug standardværdi 1
                        }

                        String enhed = dele[6].trim();
                        Vare vare = new Vare(ean, navn, dato, pris, antal, enhed);
                        tilbudsVarer.put(ean, vare);

                    } catch (Exception e) {
                        // Ignorer fejl i enkeltlinjer
                    }
                }
            }
            System.out.println("Indlæste " + tilbudsVarer.size() + " tilbudsvarer fra " + filnavn);
        } catch (IOException e) {
            System.err.println("Fejl ved indlæsning af " + filnavn + ": " + e.getMessage());
        }
    }

    private LocalDate parseDato(String datoStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            return LocalDate.parse(datoStr, formatter);
        } catch (Exception e) {
            return LocalDate.now();
        }
    }

    public Vare hentVare(String ean) {
        return alleVarer.get(ean);
    }

    public Vare hentTilbudsVare(String ean) {
        return tilbudsVarer.get(ean);
    }

    public boolean erPaaTilbud(String ean) {
        return tilbudsVarer.containsKey(ean);
    }

    public Map<String, Vare> getAlleVarer() {
        return alleVarer;
    }

    public Map<String, Vare> getTilbudsVarer() {
        return tilbudsVarer;
    }
}