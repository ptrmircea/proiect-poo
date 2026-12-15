package pulovar_cardigan;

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

public class GUIPulovarCardigan extends JFrame {
    public GUIPulovarCardigan(Object[] pulovare, Object[] cardigane) {
        super("Pulovare si cardigane");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextField campPretMax = new JTextField(7);
        JComboBox<String> listaAnotimp = new JComboBox<>(new String[]{"iarna", "primavara", "vara", "toamna"});
        JButton butonPulovare = new JButton("Cauta pulovare");
        JPanel randPulovare = new JPanel(new FlowLayout(FlowLayout.LEFT));
        randPulovare.add(new JLabel("Pret maxim:"));
        randPulovare.add(campPretMax);
        randPulovare.add(new JLabel("Anotimp:"));
        randPulovare.add(listaAnotimp);
        randPulovare.add(butonPulovare);

        JComboBox<String> listaMarimi = new JComboBox<>(new String[]{"S", "M", "L", "XL"});
        JComboBox<String> listaGluga = new JComboBox<>(new String[]{"Da", "Nu"});
        JButton butonCardigane = new JButton("Cauta cardigane");
        JPanel randCardigane = new JPanel(new FlowLayout(FlowLayout.LEFT));
        randCardigane.add(new JLabel("Marime:"));
        randCardigane.add(listaMarimi);
        randCardigane.add(new JLabel("Gluga:"));
        randCardigane.add(listaGluga);
        randCardigane.add(butonCardigane);

        JPanel filtre = new JPanel(new GridLayout(2, 1));
        filtre.add(randPulovare);
        filtre.add(randCardigane);
        add(filtre, BorderLayout.NORTH);

        JTextArea rezultate = new JTextArea(12, 65);
        rezultate.setEditable(false);
        rezultate.setLineWrap(true);
        rezultate.setWrapStyleWord(true);
        add(new JScrollPane(rezultate), BorderLayout.CENTER);

        butonPulovare.addActionListener(e -> {
            try {
                double pretMax = Double.parseDouble(campPretMax.getText());
                String anotimp = (String) listaAnotimp.getSelectedItem();
                rezultate.setText(filtreazaPulovare(pulovare, pretMax, anotimp));
            } catch (NumberFormatException exceptie) {
                rezultate.setText("Introdu un pret maxim valid, cu punct pentru zecimale.");
            }
        });

        butonCardigane.addActionListener(e -> {
            String marime = (String) listaMarimi.getSelectedItem();
            boolean areGluga = "Da".equals(listaGluga.getSelectedItem());
            rezultate.setText(filtreazaCardigane(cardigane, marime, areGluga));
        });

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private String filtreazaPulovare(Object[] v, double pretMax, String anotimp) {
        String rezultat = "";
        for (Object o : v) {
            Pulovar p = (Pulovar) o;
            if (p.getPret() <= pretMax && p.getAnotimp().equalsIgnoreCase(anotimp)) {
                rezultat += p + "\n";
            }
        }
        if (rezultat.isEmpty()) {
            return "Niciun pulovar nu respecta conditiile.\n";
        }
        return rezultat;
    }

    private String filtreazaCardigane(Object[] v, String marime, boolean areGluga) {
        String rezultat = "";
        for (Object o : v) {
            Cardigan c = (Cardigan) o;
            if (c.getMarime().equalsIgnoreCase(marime) && c.isAreGluga() == areGluga) {
                rezultat += c + "\n";
            }
        }
        if (rezultat.isEmpty()) {
            return "Niciun cardigan nu respecta conditiile.\n";
        }
        return rezultat;
    }
}