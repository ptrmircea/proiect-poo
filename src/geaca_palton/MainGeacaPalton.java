package geaca_palton;
import comun.Imbracaminte;
import java.util.Scanner;

public class MainGeacaPalton {

    public static Object[] getVectorGeci() {
        Geaca g1 = new Geaca();
        g1.setBrand("Bershka");
        g1.setMarime("S");
        g1.setCuloare("Albastru");
        g1.setMaterial("Denim");
        g1.setPret(250);
        g1.setStoc(7);
        g1.setTipGeaca("Denim");
        g1.setAreGluga(false);
        g1.setImpermeabila(false);
        g1.setSezon("Primavara");
        g1.setNumarBuzunare(4);

        Geaca g2 = new Geaca("Prada", "L", "Negru", "Poliester", 600, 5,
                "Casual", true, true, "Iarna", 4);
        Geaca g3 = new Geaca(g2);

        Object[] vGeci = new Object[10];
        vGeci[0] = g1;
        vGeci[1] = g2;
        vGeci[2] = g3;
        vGeci[3] = new Geaca("Columbia", "M", "Albastru", "Fas", 550, 7, "Sport", true, true, "Iarna", 5);
        vGeci[4] = new Geaca("The North Face", "XL", "Rosu", "Gore-Tex", 900, 3, "Montan", true, true, "Iarna", 6);
        vGeci[5] = new Geaca("Zara", "S", "Verde", "Bumbac", 280, 10, "Parka", true, false, "Toamna", 4);
        vGeci[6] = new Geaca("Bershka", "M", "Albastru", "Denim", 220, 14, "Blugi", false, false, "Primavara", 4);
        vGeci[7] = new Geaca("Mango", "L", "Maro", "Piele ecologica", 350, 6, "Biker", false, false, "Toamna", 3);
        vGeci[8] = new Geaca("Nike", "M", "Gri", "Poliester", 450, 11, "Antrenament", true, true, "Primavara", 2);
        vGeci[9] = new Geaca("Adidas", "L", "Negru", "Fas", 420, 9, "Matlasata", true, false, "Iarna", 3);
        return vGeci;
    }

    public static Object[] getVectorPaltoane() {
        Palton p1 = new Palton();
        p1.setBrand("Mango");
        p1.setMarime("L");
        p1.setCuloare("Negru");
        p1.setMaterial("Stofa");
        p1.setPret(500);
        p1.setStoc(6);
        p1.setLungime("Mediu");
        p1.setCroiala("Drept");
        p1.setAreCordon(true);
        p1.setNumarNasturi(3);
        p1.setCaptusit(true);

        Palton p2 = new Palton("Massimo Dutti", "M", "Camel", "Lana", 950, 3,
                "Lung", "Cambrat", true, 4, true);
        Palton p3 = new Palton(p2);

        Object[] vPaltoane = new Object[10];
        vPaltoane[0] = p1;
        vPaltoane[1] = p2;
        vPaltoane[2] = p3;
        vPaltoane[3] = new Palton("Mango", "L", "Negru", "Stofa", 500, 6, "Mediu", "Drept", true, 3, true);
        vPaltoane[4] = new Palton("Zara", "S", "Gri", "Amestec lana", 480, 8, "Scurt", "Oversize", false, 2, true);
        vPaltoane[5] = new Palton("H&M", "M", "Bej", "Poliester", 320, 12, "Mediu", "Drept", true, 4, false);
        vPaltoane[6] = new Palton("Reserved", "XL", "Bleumarin", "Lana", 620, 4, "Lung", "Clasica", false, 6, true);
        vPaltoane[7] = new Palton("Stradivarius", "S", "Crem", "Stofa", 390, 7, "Scurt", "Cambrat", true, 3, true);
        vPaltoane[8] = new Palton("Hugo Boss", "L", "Negru", "Casmir", 1800, 2, "Lung", "Slim", false, 3, true);
        vPaltoane[9] = new Palton("Calvin Klein", "M", "Antracit", "Lana", 1100, 5, "Mediu", "Drept", false, 4, true);
        return vPaltoane;
    }

    public static void Geci_Conditii(Object[] vector,String sezon,double pretMax) {
        boolean gasit=false;
        System.out.println("\n Geci din sezonul: "+sezon+" cu pretul:" + pretMax+" lei");

        for(Object obj : vector){
            if(obj instanceof Geaca){
                Geaca g=(Geaca) obj;
                if(sezon.equalsIgnoreCase(g.getSezon())&&g.getPret()<=pretMax){
                    System.out.println(g);
                    gasit=true;
                }
            }
        }
        if(!gasit){
            System.out.println("Nu exista geci care sa indeplineasca ambele conditii");
        }
    }

    public static void Paltoane_Conditii(Object[] vector, String material, boolean captusit){
        boolean gasit=false;
        System.out.println("\n Paltoane din "+material+", captusit: "+(captusit ? "Da" : "Nu"));

        for(Object obj:vector){
            if(obj instanceof Palton){
                Palton p=(Palton) obj;
                if(material.equalsIgnoreCase(p.getMaterial())&& captusit== p.isCaptusit()) {
                    System.out.println(p);
                    gasit=true;
                }
            }
        }
        if(!gasit){
            System.out.println("Nu exista paltoane care sa indeplineasca ambele conditii");
        }
    }

    public static void main(String[] args) {
        Imbracaminte imb1 = new Imbracaminte();
        imb1.setBrand("H&M");
        imb1.setMarime("M");
        imb1.setCuloare("Gri");
        imb1.setMaterial("Bumbac");
        imb1.setPret(120);
        imb1.setStoc(10);

        Imbracaminte imb2 = new Imbracaminte("Zara", "L", "Alb", "In", 150, 12);
        Imbracaminte imb3 = new Imbracaminte(imb2);

        System.out.println("Instante Imbracaminte");
        System.out.println(imb1);
        System.out.println(imb2);
        System.out.println(imb3);
        System.out.println("Brand imb1 (cu get): " + imb1.getBrand() + ", Pret: " + imb1.getPret());

        // Vector cu 10 elem din clasa Imbracaminte
        Object[] vImbracaminte = new Object[10];
        vImbracaminte[0] = imb1;
        vImbracaminte[1] = imb2;
        vImbracaminte[2] = imb3;
        vImbracaminte[3] = new Imbracaminte("H&M", "M", "Negru", "In", 130, 8);
        vImbracaminte[4] = new Imbracaminte("Mango", "S", "Bej", "Vascoza", 180, 5);
        vImbracaminte[5] = new Imbracaminte("Bershka", "XL", "Verde", "Bumbac", 110, 20);
        vImbracaminte[6] = new Imbracaminte("Pull&Bear", "M", "Albastru", "Denim", 210, 15);
        vImbracaminte[7] = new Imbracaminte("Stradivarius", "S", "Roz", "Poliester", 140, 9);
        vImbracaminte[8] = new Imbracaminte("Reserved", "L", "Gri", "Lana", 250, 4);
        vImbracaminte[9] = new Imbracaminte("Nike", "M", "Negru", "Sintetic", 300, 18);

        // Preluam vectorii de 10 elemente din metodele statice
        Object[] vGeci = getVectorGeci();
        Object[] vPaltoane = getVectorPaltoane();

        // Parcurgerea vectorilor si afisarea tuturor elem
        System.out.println("\n ***Vector Imbracaminte***");
        for (int i = 0; i < vImbracaminte.length; i++) {
            System.out.println((i + 1) + ". " + vImbracaminte[i]);
        }

        System.out.println("\n ***Vector Geci***");
        for (int i = 0; i < vGeci.length; i++) {
            System.out.println((i + 1) + ". " + vGeci[i]);
        }

        System.out.println("\n ***Vector Paltoane***");
        for (int i = 0; i < vPaltoane.length; i++) {
            System.out.println((i + 1) + ". " + vPaltoane[i]);
        }

        Scanner sc = new Scanner(System.in);

        System.out.println("Filtre Geci:");
        System.out.print("Introduceti sezonul gecii: ");
        String sez = sc.nextLine();
        System.out.print("Introduceti pretul maxim:");
        double pretMaxim = sc.nextDouble();
        sc.nextLine();
        Geci_Conditii(vGeci, sez, pretMaxim);

        System.out.println("Filtre Paltoane:");
        System.out.print("Introduceti materialul paltonului: ");
        String mat = sc.nextLine();
        System.out.print("Sa fie captusit? (Da/Nu):");
        boolean capt = sc.nextLine().equalsIgnoreCase("Da");
        Paltoane_Conditii(vPaltoane, mat, capt);
        sc.close();
    }
}
