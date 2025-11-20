package supermarked.robot;

import java.time.LocalDate;

public class Vare {
    private String ean;
    private String navn;
    private LocalDate prisAendringsDato;
    private double pris;
    private int antal;
    private String enhed;

    public Vare(String ean, String navn, LocalDate prisAendringsDato, double pris, int antal, String enhed) {
        this.ean = ean;
        this.navn = navn;
        this.prisAendringsDato = prisAendringsDato;
        this.pris = pris;
        this.antal = antal;
        this.enhed = enhed;
    }

    public String getEan() {
        return ean;
    }

    public String getNavn() {
        return navn;
    }

    public LocalDate getPrisAendringsDato() {
        return prisAendringsDato;
    }

    public double getPris() {
        return pris;
    }

    public int getAntal() {
        return antal;
    }

    public String getEnhed() {
        return enhed;
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%d %s) - %.2f kr", ean, navn, antal, enhed, pris);
    }
}