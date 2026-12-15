package tricou_camasa;

import comun.Imbracaminte;
import java.util.Scanner;
import javax.swing.SwingUtilities;

public class MainTricouCamasa {
    public static void main(String[] args) {
        Imbracaminte articolFaraArg = new Imbracaminte();
        Tricou tricouFaraArg = new Tricou();
        Camasa camasaFaraArg = new Camasa();

        System.out.println("Constructori fara argumente:");
        System.out.println("Articol: " + articolFaraArg);
        System.out.println("Tricou: " + tricouFaraArg);
        System.out.println("Camasa: " + camasaFaraArg);

        Imbracaminte articol = new Imbracaminte("Levi's", "32", "albastru", "denim", 150.0, 5);
        Tricou tricou = new Tricou("Nike", "M", "albastru", "bumbac", 100.0, 20, true, true, "rotund", "regular", "Romania");
        Camasa camasa = new Camasa("Zara", "L", "alb", "bumbac", 200.0, 8, true, true, "clasic", "slim", "dungi");

        System.out.println();
        System.out.println("Constructori cu toate argumentele:");
        System.out.println("Articol: " + articol);
        System.out.println("Tricou: " + tricou);
        System.out.println("Camasa: " + camasa);

        Imbracaminte copieArticol = new Imbracaminte(articol);
        Tricou copieTricou = new Tricou(tricou);
        Camasa copieCamasa = new Camasa(camasa);

        copieArticol.setBrand("Adidas");
        copieTricou.setBrand("Puma");
        copieCamasa.setBrand("Hugo Boss");

        System.out.println();
        System.out.println("Constructori de copiere:");
        System.out.println("Articol original: " + articol);
        System.out.println("Articol copie: " + copieArticol);
        System.out.println("Tricou original: " + tricou);
        System.out.println("Tricou copie: " + copieTricou);
        System.out.println("Camasa original: " + camasa);
        System.out.println("Camasa copie: " + copieCamasa);

        articol.setBrand("Wrangler");
        articol.setMarime("34");
        articol.setCuloare("negru");
        articol.setMaterial("bumbac");
        articol.setPret(180.0);
        articol.setStoc(12);

        tricou.setMarime("L");
        tricou.setAreImprimeu(false);
        tricou.setManecaScurta(false);
        tricou.setTipGuler("V");
        tricou.setCroiala("slim");
        tricou.setTaraProductie("Turcia");

        camasa.setCuloare("albastru");
        camasa.setEleganta(false);
        camasa.setManecaLunga(false);
        camasa.setTipGuler("polo");
        camasa.setCroiala("regular");
        camasa.setModel("carouri");

        System.out.println();
        System.out.println("Set si get:");
        System.out.println("Articol: " + articol.getBrand() + ", " + articol.getMarime() + ", " + articol.getCuloare() + ", " + articol.getMaterial() + ", " + articol.getPret() + ", " + articol.getStoc());
        System.out.println("Tricou: " + tricou.getMarime() + ", imprimeu " + tricou.isAreImprimeu() + ", maneca scurta " + tricou.isManecaScurta() + ", guler " + tricou.getTipGuler() + ", croiala " + tricou.getCroiala() + ", tara " + tricou.getTaraProductie());
        System.out.println("Camasa: " + camasa.getCuloare() + ", eleganta " + camasa.isEleganta() + ", maneca lunga " + camasa.isManecaLunga() + ", guler " + camasa.getTipGuler() + ", croiala " + camasa.getCroiala() + ", model " + camasa.getModel());

        articol.aplicaReducere(50);
        tricou.aplicaReducere(10);
        camasa.aplicaReducere(25);

        System.out.println();
        System.out.println("Dupa reducere:");
        System.out.println("Articol pret: " + articol.getPret());
        System.out.println("Tricou pret: " + tricou.getPret());
        System.out.println("Camasa pret: " + camasa.getPret());

        System.out.println();
        System.out.println("Disponibilitate:");
        System.out.println("Articol, 10 buc: " + articol.verificaDisponibilitate(10));
        System.out.println("Tricou, 5 buc: " + tricou.verificaDisponibilitate(5));
        System.out.println("Camasa, 10 buc: " + camasa.verificaDisponibilitate(10));

        System.out.println();
        System.out.println("Dupa modificari:");
        System.out.println(articol);
        System.out.println(tricou);
        System.out.println(camasa);

        Object[] tricouri = creeazaTricouri();
        Object[] camasi = creeazaCamasi();

        System.out.println();
        System.out.println("Vector tricouri:");
        for (int i = 0; i < tricouri.length; i++) {
            System.out.println((i + 1) + ". " + tricouri[i]);
        }

        System.out.println();
        System.out.println("Vector camasi:");
        for (int i = 0; i < camasi.length; i++) {
            System.out.println((i + 1) + ". " + camasi[i]);
        }

        // ex 4
        System.out.println();
        Scanner sc = new Scanner(System.in);
        System.out.print("Pret maxim tricou (cu punct pentru zecimale): ");
        double pretMax = Double.parseDouble(sc.nextLine());
        System.out.print("Culoare tricou: ");
        String culoare = sc.nextLine().trim();
        System.out.println("Rezultate tricouri:");
        afiseazaTricouri(tricouri, pretMax, culoare);

        System.out.println();
        System.out.print("Marime camasa: ");
        String marime = sc.nextLine().trim();
        System.out.print("Camasa eleganta (da/nu): ");
        boolean eleganta = sc.nextLine().trim().equalsIgnoreCase("da");
        System.out.println("Rezultate camasi:");
        afiseazaCamasi(camasi, marime, eleganta);
        sc.close();
    }

    public static void deschideFereastra() {
        Object[] tricouri = creeazaTricouri();
        Object[] camasi = creeazaCamasi();
        SwingUtilities.invokeLater(() -> new GUITricouCamasa(tricouri, camasi));
    }

    private static Object[] creeazaTricouri() {
        return new Object[] {
            new Tricou("Nike", "S", "albastru", "bumbac", 100.0, 20, true, true, "rotund", "regular", "Romania"),
            new Tricou("Adidas", "M", "negru", "bumbac", 85.5, 30, false, true, "rotund", "slim", "Germania"),
            new Tricou("Puma", "L", "alb", "poliester", 70.0, 15, true, true, "V", "oversize", "Turcia"),
            new Tricou("Zara", "M", "gri", "bumbac", 59.9, 25, false, true, "polo", "regular", "Spania"),
            new Tricou("H&M", "S", "verde", "bumbac", 39.9, 40, true, true, "rotund", "oversize", "Bangladesh"),
            new Tricou("Levi's", "L", "negru", "bumbac", 120.0, 10, true, true, "rotund", "regular", "Romania"),
            new Tricou("Reserved", "XL", "albastru", "poliester", 49.0, 18, false, false, "V", "slim", "Polonia"),
            new Tricou("Bershka", "M", "rosu", "bumbac", 55.0, 22, true, true, "rotund", "oversize", "Turcia"),
            new Tricou("Tommy", "L", "alb", "bumbac", 140.0, 12, false, true, "polo", "slim", "Portugalia"),
            new Tricou("Lacoste", "M", "galben", "bumbac", 180.0, 7, false, true, "polo", "regular", "Franta")
        };
    }

    private static Object[] creeazaCamasi() {
        return new Object[] {
            new Camasa("Zara", "L", "alb", "bumbac", 200.0, 8, true, false, "italian", "slim", "uni"),
            new Camasa("Hugo Boss", "M", "albastru", "bumbac", 450.0, 5, true, false, "italian", "slim", "dungi"),
            new Camasa("H&M", "S", "alb", "bumbac", 89.9, 25, false, true, "button-down", "regular", "uni"),
            new Camasa("Tommy", "L", "albastru", "bumbac", 260.0, 9, true, false, "button-down", "regular", "carouri"),
            new Camasa("Massimo Dutti", "M", "negru", "poliester", 320.0, 6, true, false, "italian", "slim", "uni"),
            new Camasa("Reserved", "XL", "gri", "bumbac", 120.0, 14, false, true, "clasic", "regular", "dungi"),
            new Camasa("Mango", "S", "roz", "bumbac", 99.0, 11, false, true, "clasic", "relaxed", "uni"),
            new Camasa("Calvin Klein", "L", "alb", "bumbac", 380.0, 4, true, false, "italian", "slim", "dungi"),
            new Camasa("Pull&Bear", "M", "verde", "bumbac", 79.0, 20, false, true, "button-down", "oversize", "carouri"),
            new Camasa("Lacoste", "M", "albastru", "bumbac", 290.0, 10, false, false, "polo", "regular", "uni")
        };
    }

    public static void afiseazaTricouri(Object[] v, double pretMax, String culoare) {
        boolean gasit = false;
        for (Object o : v) {
            Tricou t = (Tricou) o;
            if (t.getPret() <= pretMax && t.getCuloare().equalsIgnoreCase(culoare)) {
                System.out.println(t);
                gasit = true;
            }
        }
        if (!gasit) {
            System.out.println("Niciun tricou nu respecta conditiile.");
        }
    }

    public static void afiseazaCamasi(Object[] v, String marime, boolean eleganta) {
        boolean gasit = false;
        for (Object o : v) {
            Camasa c = (Camasa) o;
            if (c.getMarime().equalsIgnoreCase(marime) && c.isEleganta() == eleganta) {
                System.out.println(c);
                gasit = true;
            }
        }
        if (!gasit) {
            System.out.println("Nicio camasa nu respecta conditiile.");
        }
    }
}
