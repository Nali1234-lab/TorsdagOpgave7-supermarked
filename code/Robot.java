package supermarked.robot;

import java.util.*;

public class Robot {
    private Map<String, Vare> alleVarer;
    private Random random;

    public Robot(Map<String, Vare> alleVarer) {
        this.alleVarer = alleVarer;
        this.random = new Random();
    }

    public List<Vare> fyldKurv() {
        List<Vare> kurv = new ArrayList<>();
        List<Vare> varerListe = new ArrayList<>(alleVarer.values());

        if (varerListe.isEmpty()) return kurv;

        int antalForskelligeVarer = 5 + random.nextInt(11);
        antalForskelligeVarer = Math.min(antalForskelligeVarer, varerListe.size());

        Collections.shuffle(varerListe);

        for (int i = 0; i < antalForskelligeVarer; i++) {
            Vare vare = varerListe.get(i);
            int antal = 1 + random.nextInt(4);

            for (int j = 0; j < antal; j++) {
                kurv.add(vare);
            }
        }

        Collections.shuffle(kurv);
        return kurv;
    }
}