package fusta_pantalon;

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

public class GUIFustaPantaloni extends JFrame {
    public GUIFustaPantaloni(Object[] fuste, Object[] pantaloni) {
        super("Fuste si pantaloni");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JComboBox<String> listaCroi = new JComboBox<>(new String[]{"clos", "evazat", "creion", "plisat"});
        JComboBox<String> listaFermoar = new JComboBox<>(new String[]{"Da", "Nu"});
        JButton butonFuste = new JButton("Cauta fuste");
        JPanel randFuste = new JPanel(new FlowLayout(FlowLayout.LEFT));
        randFuste.add(new JLabel("Croi:"));
        randFuste.add(listaCroi);
        randFuste.add(new JLabel("Fermoar:"));
        randFuste.add(listaFermoar);
        randFuste.add(butonFuste);

        JTextField campPretMax = new JTextField(7);
        JTextField campMaterial = new JTextField(10);
        JButton butonPantaloni = new JButton("Cauta pantaloni");
        JPanel randPantaloni = new JPanel(new FlowLayout(FlowLayout.LEFT));
        randPantaloni.add(new JLabel("Pret maxim:"));
        randPantaloni.add(campPretMax);
        randPantaloni.add(new JLabel("Material:"));
        randPantaloni.add(campMaterial);
        randPantaloni.add(butonPantaloni);

        JPanel filtre = new JPanel(new GridLayout(2, 1));
        filtre.add(randFuste);
        filtre.add(randPantaloni);
        add(filtre, BorderLayout.NORTH);

        JTextArea rezultate = new JTextArea(12, 65);
        rezultate.setEditable(false);
        rezultate.setLineWrap(true);
        rezultate.setWrapStyleWord(true);
        add(new JScrollPane(rezultate), BorderLayout.CENTER);

        butonFuste.addActionListener(e -> {
            String tipCroi = (String) listaCroi.getSelectedItem();
            boolean cuFermoar = "Da".equals(listaFermoar.getSelectedItem());
            rezultate.setText(filtreazaFuste(fuste, tipCroi, cuFermoar));
        });

        butonPantaloni.addActionListener(e -> {
            try {
                double pretMax = Double.parseDouble(campPretMax.getText());
                String material = campMaterial.getText().trim();
                rezultate.setText(filtreazaPantaloni(pantaloni, pretMax, material));
            } catch (NumberFormatException exceptie) {
                rezultate.setText("Introdu un pret maxim valid, cu punct pentru zecimale.");
            }
        });

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private String filtreazaFuste(Object[] v, String tipCroi, boolean cuFermoar) {
        String rezultat = "";
        for (Object o : v) {
            Fusta f = (Fusta) o;
            if (f.getTipCroi().equalsIgnoreCase(tipCroi) && f.isCuFermoar() == cuFermoar) {
                rezultat += f + "\n";
            }
        }
        if (rezultat.isEmpty()) {
            return "Nicio fusta nu respecta conditiile.\n";
        }
        return rezultat;
    }
    private String filtreazaPantaloni(Object[] v, double pretMax, String material) {
        String rezultat = "";
        for (Object o : v) {
            Pantalon p = (Pantalon) o;
            if (p.getPret() <= pretMax && p.getMaterial().equalsIgnoreCase(material)) {
                rezultat += p + "\n";
            }
        }
        if (rezultat.isEmpty()) {
            return "Niciun pantalon nu respecta conditiile.\n";
        }
        return rezultat;
    }
}



