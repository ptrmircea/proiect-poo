package fusta_pantalon;

import comun.Imbracaminte;
import java.util.Scanner;
import javax.swing.SwingUtilities;

public class MainFustaPantaloni {
    public static void main(String[] args) {
        Imbracaminte articolFaraArg = new Imbracaminte();
        Fusta fustaFaraArg = new Fusta();
        Pantalon pantalonFaraArg = new Pantalon();

        System.out.println("Constructori fara argumente:");
        System.out.println("Articol: " + articolFaraArg);
        System.out.println("Fusta: " + fustaFaraArg);
        System.out.println("Pantalon: " + pantalonFaraArg);

        Imbracaminte articol = new Imbracaminte("Diesel", "32", "albastru", "denim", 150.0, 5);
        Fusta fusta = new Fusta("Orsay", "S", "negru", "poliester", 90.0, 15, true, true, "mini", "clos");
        Pantalon pantalon = new Pantalon("Guess", "M", "bej", "bumbac", 200.0, 8, true, true, "cargo", "inalta");

        System.out.println();
        System.out.println("Constructori cu toate argumentele:");
        System.out.println("Articol: " + articol);
        System.out.println("Fusta: " + fusta);
        System.out.println("Pantalon: " + pantalon);

        Imbracaminte copieArticol = new Imbracaminte(articol);
        Fusta copieFusta = new Fusta(fusta);
        Pantalon copiePantalon = new Pantalon(pantalon);

        copieArticol.setBrand("Gap");
        copieFusta.setBrand("Desigual");
        copiePantalon.setBrand("Replay");

        System.out.println();
        System.out.println("Constructori de copiere:");
        System.out.println("Articol original: " + articol);
        System.out.println("Articol copie: " + copieArticol);
        System.out.println("Fusta originala: " + fusta);
        System.out.println("Fusta copie: " + copieFusta);
        System.out.println("Pantalon original: " + pantalon);
        System.out.println("Pantalon copie: " + copiePantalon);

        articol.setBrand("Pepe Jeans");
        articol.setMarime("34");
        articol.setCuloare("negru");
        articol.setMaterial("bumbac");
        articol.setPret(180.0);
        articol.setStoc(12);

        fusta.setMarime("M");
        fusta.setCuFermoar(false);
        fusta.setCaptusita(false);
        fusta.setLungime("maxi");
        fusta.setTipCroi("evazat");

        pantalon.setCuloare("negru");
        pantalon.setCuCurea(false);
        pantalon.setCuBuzunare(false);
        pantalon.setModel("blugi");
        pantalon.setTalie("medie");

        System.out.println();
        System.out.println("Set si get:");
        System.out.println("Articol: " + articol.getBrand() + ", " + articol.getMarime() + ", " + articol.getCuloare() + ", " + articol.getMaterial() + ", " + articol.getPret() + ", " + articol.getStoc());
        System.out.println("Fusta: " + fusta.getMarime() + ", fermoar " + fusta.isCuFermoar() + ", captusita " + fusta.isCaptusita() + ", lungime " + fusta.getLungime() + ", croi " + fusta.getTipCroi());
        System.out.println("Pantalon: " + pantalon.getCuloare() + ", curea " + pantalon.isCuCurea() + ", buzunare " + pantalon.isCuBuzunare() + ", model " + pantalon.getModel() + ", talie " + pantalon.getTalie());

        articol.aplicaReducere(40);
        fusta.aplicaReducere(20);
        pantalon.aplicaReducere(15);

        System.out.println();
        System.out.println("Dupa reducere:");
        System.out.println("Articol pret: " + articol.getPret());
        System.out.println("Fusta pret: " + fusta.getPret());
        System.out.println("Pantalon pret: " + pantalon.getPret());

        System.out.println();
        System.out.println("Disponibilitate:");
        System.out.println("Articol, 15 buc: " + articol.verificaDisponibilitate(15));
        System.out.println("Fusta, 20 buc: " + fusta.verificaDisponibilitate(20));
        System.out.println("Pantalon, 25 buc: " + pantalon.verificaDisponibilitate(25));

        System.out.println();
        System.out.println("Dupa modificari:");
        System.out.println(articol);
        System.out.println(fusta);
        System.out.println(pantalon);

        Object[] fuste = creeazaFuste();
        Object[] pantaloni = creeazaPantaloni();

        System.out.println();
        System.out.println("Vector fuste:");
        for (int i = 0; i < fuste.length; i++) {
            System.out.println((i + 1) + ". " + fuste[i]);
        }

        System.out.println();
        System.out.println("Vector pantaloni:");
        for (int i = 0; i < pantaloni.length; i++) {
            System.out.println((i + 1) + ". " + pantaloni[i]);
        }

        // ex 4
        System.out.println();
        Scanner sc = new Scanner(System.in);
        System.out.print("Tip croi fusta (clos/evazat/creion/plisat): ");
        String tipCroi = sc.nextLine().trim();
        System.out.print("Fusta cu fermoar (da/nu): ");
        boolean cuFermoar = sc.nextLine().trim().equalsIgnoreCase("da");
        System.out.println("Rezultate fuste:");
        afiseazaFuste(fuste, tipCroi, cuFermoar);

        System.out.println();
        System.out.print("Pret maxim pantalon (cu punct pentru zecimale): ");
        double pretMax = Double.parseDouble(sc.nextLine());
        System.out.print("Material pantalon: ");
        String material = sc.nextLine().trim();
        System.out.println("Rezultate pantaloni:");
        afiseazaPantaloni(pantaloni, pretMax, material);
        sc.close();
    }

    public static void deschideFereastra() {
        Object[] fuste = creeazaFuste();
        Object[] pantaloni = creeazaPantaloni();
        SwingUtilities.invokeLater(() -> new GUIFustaPantaloni(fuste, pantaloni));
    }

    private static Object[] creeazaFuste() {
        return new Object[] {
                new Fusta("Orsay", "S", "negru", "poliester", 90.0, 15, true, true, "mini", "clos"),
                new Fusta("Stradivarius", "M", "alb", "bumbac", 120.0, 10, false, true, "midi", "evazat"),
                new Fusta("Desigual", "S", "rosu", "satin", 150.0, 8, true, false, "maxi", "creion"),
                new Fusta("Benetton", "L", "gri", "lana", 110.0, 12, true, true, "midi", "clos"),
                new Fusta("Terranova", "XS", "albastru", "denim", 85.0, 20, false, false, "mini", "evazat"),
                new Fusta("Sinsay", "M", "verde", "poliester", 70.0, 18, true, false, "mini", "clos"),
                new Fusta("Cropp", "S", "roz", "bumbac", 65.0, 22, false, true, "midi", "evazat"),
                new Fusta("Vero Moda", "M", "negru", "piele", 350.0, 4, true, true, "midi", "creion"),
                new Fusta("Guess", "L", "bleumarin", "bumbac", 200.0, 7, true, false, "maxi", "clos"),
                new Fusta("Superdry", "S", "alb", "bumbac", 260.0, 6, false, true, "mini", "plisat")
        };
    }

    private static Object[] creeazaPantaloni() {
        return new Object[] {
                new Pantalon("Guess", "M", "bej", "bumbac", 200.0, 8, true, true, "cargo", "inalta"),
                new Pantalon("Diesel", "L", "albastru", "denim", 349.0, 10, true, true, "blugi", "medie"),
                new Pantalon("Colin's", "S", "negru", "bumbac", 119.0, 25, false, true, "chino", "medie"),
                new Pantalon("Under Armour", "M", "gri", "poliester", 220.0, 14, false, true, "jogger", "joasa"),
                new Pantalon("Champion", "L", "negru", "poliester", 250.0, 12, false, true, "trening", "medie"),
                new Pantalon("Jack&Jones", "M", "maro", "bumbac", 139.0, 16, true, true, "eleganti", "inalta"),
                new Pantalon("Esprit", "S", "alb", "in", 180.0, 9, true, false, "evazati", "inalta"),
                new Pantalon("Pepe Jeans", "M", "albastru", "denim", 129.0, 20, false, true, "blugi", "joasa"),
                new Pantalon("Replay", "XL", "bleumarin", "bumbac", 300.0, 5, true, true, "chino", "medie"),
                new Pantalon("New Balance", "L", "negru", "lana", 420.0, 4, true, true, "eleganti", "medie")
        };
    }

    public static void afiseazaFuste(Object[] v, String tipCroi, boolean cuFermoar) {
        boolean gasit = false;
        for (Object o : v) {
            Fusta f = (Fusta) o;
            if (f.getTipCroi().equalsIgnoreCase(tipCroi) && f.isCuFermoar() == cuFermoar) {
                System.out.println(f);
                gasit = true;
            }
        }
        if (!gasit) {
            System.out.println("Nicio fusta nu respecta conditiile.");
        }
    }

    public static void afiseazaPantaloni(Object[] v, double pretMax, String material) {
        boolean gasit = false;
        for (Object o : v) {
            Pantalon p = (Pantalon) o;
            if (p.getPret() <= pretMax && p.getMaterial().equalsIgnoreCase(material)) {
                System.out.println(p);
                gasit = true;
            }
        }
        if (!gasit) {
            System.out.println("Niciun pantalon nu respecta conditiile.");
        }
    }
}