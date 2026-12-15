package pulovar_cardigan;

import comun.Imbracaminte;
import java.util.Scanner;
import javax.swing.SwingUtilities;

public class MainPulovarCardigan {
    public static void main(String[] args) {

        Imbracaminte articolFaraArg = new Imbracaminte();
        Pulovar pulovarFaraArg = new Pulovar();
        Cardigan cardiganFaraArg = new Cardigan();

        System.out.println("Constructori fara argumente:");
        System.out.println("Articol: " + articolFaraArg);
        System.out.println("Pulovar: " + pulovarFaraArg);
        System.out.println("Cardigan: " + cardiganFaraArg);

        Imbracaminte articol = new Imbracaminte("Zara", "L", "negru", "bumbac", 100.0, 15);
        Pulovar pulovar = new Pulovar("ZaraKnit", "L", "bej", "lana merinos", 200.0, 10,
                "pe gat", "gros", 90.0, "iarna", true);
        Cardigan cardigan = new Cardigan("Mango", "S", "crem", "bumbac organic", 150.0, 8,
                7, "nasturi", "lung", false, "gri");

        System.out.println();
        System.out.println("Constructori cu toate argumentele:");
        System.out.println("Articol: " + articol);
        System.out.println("Pulovar: " + pulovar);
        System.out.println("Cardigan: " + cardigan);

        Imbracaminte copieArticol = new Imbracaminte(articol);
        Pulovar copiePulovar = new Pulovar(pulovar);
        Cardigan copieCardigan = new Cardigan(cardigan);

        copieArticol.setBrand("Adidas");
        copiePulovar.setBrand("Tommy");
        copieCardigan.setBrand("Reserved");

        System.out.println();
        System.out.println("Constructori de copiere :");
        System.out.println("Articol original: " + articol);
        System.out.println("Articol copie: " + copieArticol);
        System.out.println("Pulovar original: " + pulovar);
        System.out.println("Pulovar copie: " + copiePulovar);
        System.out.println("Cardigan original: " + cardigan);
        System.out.println("Cardigan copie: " + copieCardigan);

        // met. set si get
        pulovar.setMarime("M");
        pulovar.setCuloare("gri");
        pulovar.setTipGuler("rotund");
        pulovar.setGrosime("subtire");
        pulovar.setCompozitieLana(60.0);
        pulovar.setAnotimp("toamna");
        pulovar.setEsteUnisex(false);

        cardigan.setMarime("M");
        cardigan.setCuloare("verde");
        cardigan.setNrNasturi(5);
        cardigan.setTipInchidere("fermoar");
        cardigan.setLungime("scurt");
        cardigan.setAreGluga(true);
        cardigan.setCuloareCaptuseala("alb");

        System.out.println();
        System.out.println("Set si get:");
        System.out.println("Pulovar: " + pulovar.getMarime() + ", " + pulovar.getCuloare()
                + ", guler " + pulovar.getTipGuler() + ", grosime " + pulovar.getGrosime()
                + ", lana " + pulovar.getCompozitieLana() + "%, anotimp " + pulovar.getAnotimp()
                + ", unisex " + pulovar.isEsteUnisex());
        System.out.println("Cardigan: " + cardigan.getMarime() + ", " + cardigan.getCuloare()
                + ", nasturi " + cardigan.getNrNasturi() + ", inchidere " + cardigan.getTipInchidere()
                + ", lungime " + cardigan.getLungime() + ", gluga " + cardigan.isAreGluga()
                + ", captuseala " + cardigan.getCuloareCaptuseala());

        // met. intf  aplicaReducere
        System.out.println();
        System.out.println("Reducere:");
        System.out.println("Articol pret inainte: " + articol.getPret());
        articol.aplicaReducere(10);
        System.out.println("Articol pret dupa 10%: " + articol.getPret());

        System.out.println("Pulovar pret inainte: " + pulovar.getPret());
        pulovar.aplicaReducere(25);
        System.out.println("Pulovar pret dupa 25%: " + pulovar.getPret());

        System.out.println("Cardigan pret inainte: " + cardigan.getPret());
        cardigan.aplicaReducere(20);
        System.out.println("Cardigan pret dupa 20%: " + cardigan.getPret());

        //  met din interfata  verificaDisponibilitate
        System.out.println();
        System.out.println("Disponibilitate:");
        System.out.println("Articol, 10 buc (stoc " + articol.getStoc() + "): " + articol.verificaDisponibilitate(10));
        System.out.println("Pulovar, 4 buc (stoc " + pulovar.getStoc() + "): " + pulovar.verificaDisponibilitate(4));
        System.out.println("Cardigan, 20 buc (stoc " + cardigan.getStoc() + "): " + cardigan.verificaDisponibilitate(20));


        Imbracaminte x = pulovar;
        Imbracaminte y = cardigan;

        System.out.println();
        System.out.println("Polimorfism (se apeleaza toString din clasa reala a obiectului):");
        System.out.println(x);
        System.out.println(y);

        // set finala a obiectelor
        System.out.println();
        System.out.println("Dupa modificari:");
        System.out.println(articol);
        System.out.println(pulovar);
        System.out.println(cardigan);

        // vector cu 10 pulovare
        Object[] pulovare = new Object[10];
        pulovare[0] = new Pulovar("ZaraKnit", "L", "bej", "lana merinos", 200.0,
                10, "pe gat", "gros", 90.0, "iarna", true);
        pulovare[1] = new Pulovar("Mango", "M", "gri", "bumbac", 150.0,
                15, "rotund", "subtire", 40.0, "primavara", false);
        pulovare[2] = new Pulovar("H&M", "S", "negru", "acril", 90.0,
                20, "pe gat", "mediu", 20.0, "toamna", true);
        pulovare[3] = new Pulovar("Tommy", "XL", "bleumarin", "lana merinos", 250.0,
                5, "v", "gros", 80.0, "iarna", false);
        pulovare[4] = new Pulovar("Zara", "M", "rosu", "bumbac", 120.0,
                12, "rotund", "subtire", 30.0, "primavara", true);
        pulovare[5] = new Pulovar("Nike", "L", "alb", "poliester", 100.0,
                25, "pe gat", "mediu", 10.0, "vara", true);
        pulovare[6] = new Pulovar("Reserved", "S", "verde", "lana", 180.0,
                8, "v", "gros", 70.0, "iarna", false);
        pulovare[7] = new Pulovar("Pull&Bear", "M", "galben", "bumbac", 95.0,
                18, "rotund", "subtire", 25.0, "primavara", true);
        pulovare[8] = new Pulovar();
        pulovare[9] = new Pulovar(pulovar);

        // vector cu 10 cardigane
        Object[] cardigane = new Object[10];
        cardigane[0] = new Cardigan("Mango", "S", "crem", "bumbac organic", 150.0,
                8, 7, "nasturi", "lung", false, "gri");
        cardigane[1] = new Cardigan("Zara", "M", "negru", "lana", 200.0,
                10, 5, "fermoar", "scurt", true, "negru");
        cardigane[2] = new Cardigan("H&M", "L", "bej", "bumbac", 130.0,
                14, 6, "nasturi", "mediu", false, "bej");
        cardigane[3] = new Cardigan("Tommy", "XL", "bleumarin", "lana merinos", 220.0,
                6, 8, "nasturi", "lung", true, "alb");
        cardigane[4] = new Cardigan("Reserved", "S", "roz", "bumbac", 110.0,
                20, 4, "fermoar", "scurt", false, "roz");
        cardigane[5] = new Cardigan("Pull&Bear", "M", "gri", "acril", 90.0,
                22, 6, "nasturi", "mediu", false, "gri");
        cardigane[6] = new Cardigan("Mango", "L", "verde", "lana", 170.0,
                9, 7, "nasturi", "lung", true, "verde");
        cardigane[7] = new Cardigan("Zara", "S", "alb", "bumbac organic", 140.0,
                11, 5, "fermoar", "scurt", false, "alb");
        cardigane[8] = new Cardigan();
        cardigane[9] = new Cardigan(cardigan);

        System.out.println();
        System.out.println("Vector cu 10 pulovare:");
        for (int i = 0; i < pulovare.length; i++) {
            System.out.println(pulovare[i]);
        }

        System.out.println();
        System.out.println("Vector cu 10 cardigane:");
        for (int i = 0; i < cardigane.length; i++) {
            System.out.println(cardigane[i]);
        }

        // ex 4
        System.out.println();
        Scanner sc = new Scanner(System.in);
        System.out.print("Pret maxim pulovar (cu punct pentru zecimale): ");
        double pretMax = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Anotimp pulovar: ");
        String anotimp = sc.nextLine().trim();
        System.out.println("Rezultate pulovare:");
        afiseazaPulovare(pulovare, pretMax, anotimp);

        System.out.println();
        System.out.print("Marime cardigan: ");
        String marime = sc.nextLine().trim();
        System.out.print("Cardigan cu gluga (da/nu): ");
        boolean areGluga = sc.nextLine().trim().equalsIgnoreCase("da");
        System.out.println("Rezultate cardigane:");
        afiseazaCardigane(cardigane, marime, areGluga);
        sc.close();
    }

    public static void deschideFereastra() {
        Pulovar pulovar = new Pulovar("ZaraKnit", "L", "bej", "lana merinos", 200.0, 10,
                "pe gat", "gros", 90.0, "iarna", true);
        Cardigan cardigan = new Cardigan("Mango", "S", "crem", "bumbac organic", 150.0, 8,
                7, "nasturi", "lung", false, "gri");

        Object[] pulovare = new Object[10];
        pulovare[0] = new Pulovar("ZaraKnit", "L", "bej", "lana merinos", 200.0,
                10, "pe gat", "gros", 90.0, "iarna", true);
        pulovare[1] = new Pulovar("Mango", "M", "gri", "bumbac", 150.0,
                15, "rotund", "subtire", 40.0, "primavara", false);
        pulovare[2] = new Pulovar("H&M", "S", "negru", "acril", 90.0,
                20, "pe gat", "mediu", 20.0, "toamna", true);
        pulovare[3] = new Pulovar("Tommy", "XL", "bleumarin", "lana merinos", 250.0,
                5, "v", "gros", 80.0, "iarna", false);
        pulovare[4] = new Pulovar("Zara", "M", "rosu", "bumbac", 120.0,
                12, "rotund", "subtire", 30.0, "primavara", true);
        pulovare[5] = new Pulovar("Nike", "L", "alb", "poliester", 100.0,
                25, "pe gat", "mediu", 10.0, "vara", true);
        pulovare[6] = new Pulovar("Reserved", "S", "verde", "lana", 180.0,
                8, "v", "gros", 70.0, "iarna", false);
        pulovare[7] = new Pulovar("Pull&Bear", "M", "galben", "bumbac", 95.0,
                18, "rotund", "subtire", 25.0, "primavara", true);
        pulovare[8] = new Pulovar();
        pulovare[9] = new Pulovar(pulovar);

        Object[] cardigane = new Object[10];
        cardigane[0] = new Cardigan("Mango", "S", "crem", "bumbac organic", 150.0,
                8, 7, "nasturi", "lung", false, "gri");
        cardigane[1] = new Cardigan("Zara", "M", "negru", "lana", 200.0,
                10, 5, "fermoar", "scurt", true, "negru");
        cardigane[2] = new Cardigan("H&M", "L", "bej", "bumbac", 130.0,
                14, 6, "nasturi", "mediu", false, "bej");
        cardigane[3] = new Cardigan("Tommy", "XL", "bleumarin", "lana merinos", 220.0,
                6, 8, "nasturi", "lung", true, "alb");
        cardigane[4] = new Cardigan("Reserved", "S", "roz", "bumbac", 110.0,
                20, 4, "fermoar", "scurt", false, "roz");
        cardigane[5] = new Cardigan("Pull&Bear", "M", "gri", "acril", 90.0,
                22, 6, "nasturi", "mediu", false, "gri");
        cardigane[6] = new Cardigan("Mango", "L", "verde", "lana", 170.0,
                9, 7, "nasturi", "lung", true, "verde");
        cardigane[7] = new Cardigan("Zara", "S", "alb", "bumbac organic", 140.0,
                11, 5, "fermoar", "scurt", false, "alb");
        cardigane[8] = new Cardigan();
        cardigane[9] = new Cardigan(cardigan);

        SwingUtilities.invokeLater(() -> new GUIPulovarCardigan(pulovare, cardigane));
    }

    public static void afiseazaPulovare(Object[] v, double pretMax, String anotimp) {
        boolean gasit = false;
        for (Object o : v) {
            Pulovar p = (Pulovar) o;
            if (p.getPret() <= pretMax && p.getAnotimp().equalsIgnoreCase(anotimp)) {
                System.out.println(p);
                gasit = true;
            }
        }
        if (!gasit) {
            System.out.println("Niciun pulovar nu respecta conditiile.");
        }
    }

    public static void afiseazaCardigane(Object[] v, String marime, boolean areGluga) {
        boolean gasit = false;
        for (Object o : v) {
            Cardigan c = (Cardigan) o;
            if (c.getMarime().equalsIgnoreCase(marime) && c.isAreGluga() == areGluga) {
                System.out.println(c);
                gasit = true;
            }
        }
        if (!gasit) {
            System.out.println("Niciun cardigan nu respecta conditiile.");
        }
    }
}