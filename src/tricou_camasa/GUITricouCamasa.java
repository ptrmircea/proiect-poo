package tricou_camasa;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class GUITricouCamasa extends JFrame {
    public GUITricouCamasa(Object[] tricouri, Object[] camasi) {
        super("Tricouri si camasi");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextField campPretMax = new JTextField(7);
        JComboBox<String> listaCulori = new JComboBox<>(new String[]{"albastru", "negru", "alb", "gri", "verde", "rosu", "galben"});
        JButton butonTricouri = new JButton("Cauta tricouri");
        JPanel randTricouri = new JPanel(new FlowLayout(FlowLayout.LEFT));
        randTricouri.add(new JLabel("Pret maxim:"));
        randTricouri.add(campPretMax);
        randTricouri.add(new JLabel("Culoare:"));
        randTricouri.add(listaCulori);
        randTricouri.add(butonTricouri);

        JComboBox<String> listaMarimi = new JComboBox<>(new String[]{"S", "M", "L", "XL"});
        JComboBox<String> listaEleganta = new JComboBox<>(new String[]{"Da", "Nu"});
        JButton butonCamasi = new JButton("Cauta camasi");
        JPanel randCamasi = new JPanel(new FlowLayout(FlowLayout.LEFT));
        randCamasi.add(new JLabel("Marime:"));
        randCamasi.add(listaMarimi);
        randCamasi.add(new JLabel("Eleganta:"));
        randCamasi.add(listaEleganta);
        randCamasi.add(butonCamasi);

        JPanel filtre = new JPanel(new GridLayout(2, 1));
        filtre.add(randTricouri);
        filtre.add(randCamasi);
        add(filtre, BorderLayout.NORTH);

        JTextArea rezultate = new JTextArea(12, 65);
        rezultate.setEditable(false);
        rezultate.setLineWrap(true);
        rezultate.setWrapStyleWord(true);
        add(new JScrollPane(rezultate), BorderLayout.CENTER);

        butonTricouri.addActionListener(e -> {
            try {
                double pretMax = Double.parseDouble(campPretMax.getText());
                String culoare = (String) listaCulori.getSelectedItem();
                rezultate.setText(filtreazaTricouri(tricouri, pretMax, culoare));
            } catch (NumberFormatException exceptie) {
                rezultate.setText("Introdu un pret maxim valid, cu punct pentru zecimale.");
            }
        });

        butonCamasi.addActionListener(e -> {
            String marime = (String) listaMarimi.getSelectedItem();
            boolean eleganta = "Da".equals(listaEleganta.getSelectedItem());
            rezultate.setText(filtreazaCamasi(camasi, marime, eleganta));
        });

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private String filtreazaTricouri(Object[] v, double pretMax, String culoare) {
        String rezultat = "";
        for (Object o : v) {
            Tricou t = (Tricou) o;
            if (t.getPret() <= pretMax && t.getCuloare().equalsIgnoreCase(culoare)) {
                rezultat += t + "\n";
            }
        }
        if (rezultat.isEmpty()) {
            return "Niciun tricou nu respecta conditiile.\n";
        }
        return rezultat;
    }

    private String filtreazaCamasi(Object[] v, String marime, boolean eleganta) {
        String rezultat = "";
        for (Object o : v) {
            Camasa c = (Camasa) o;
            if (c.getMarime().equalsIgnoreCase(marime) && c.isEleganta() == eleganta) {
                rezultat += c + "\n";
            }
        }
        if (rezultat.isEmpty()) {
            return "Nicio camasa nu respecta conditiile.\n";
        }
        return rezultat;
    }
}
