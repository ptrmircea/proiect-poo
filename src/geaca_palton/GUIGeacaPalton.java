package geaca_palton;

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
import javax.swing.SwingUtilities;

public class GUIGeacaPalton extends JFrame {

    public GUIGeacaPalton(Object[] vGeci, Object[] vPaltoane) {
        super("Geci si Paltoane");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel lblSezon = new JLabel("Sezon:");
        JComboBox<String> listaSezon = new JComboBox<>(new String[]{"Iarna", "Toamna", "Primavara"});

        JLabel lblPret = new JLabel("Pret maxim:");
        JTextField campPretMax = new JTextField(7);

        JButton btnGeci = new JButton("Cauta geci");

        JPanel randGeci = new JPanel(new FlowLayout(FlowLayout.LEFT));
        randGeci.add(lblSezon);
        randGeci.add(listaSezon);
        randGeci.add(lblPret);
        randGeci.add(campPretMax);
        randGeci.add(btnGeci);

        JLabel lblMaterial = new JLabel("Material:");
        JComboBox<String> listaMaterial = new JComboBox<>(new String[]{"Lana", "Stofa", "Casmir", "Poliester", "Amestec lana"});

        JLabel lblCaptusit = new JLabel("Captusit:");
        JComboBox<String> listaCaptusit = new JComboBox<>(new String[]{"Da", "Nu"});

        JButton btnPaltoane = new JButton("Cauta paltoane");

        JPanel randPaltoane = new JPanel(new FlowLayout(FlowLayout.LEFT));
        randPaltoane.add(lblMaterial);
        randPaltoane.add(listaMaterial);
        randPaltoane.add(lblCaptusit);
        randPaltoane.add(listaCaptusit);
        randPaltoane.add(btnPaltoane);

        JPanel filtre = new JPanel(new GridLayout(2, 1));
        filtre.add(randGeci);
        filtre.add(randPaltoane);
        add(filtre, BorderLayout.NORTH);

        JTextArea rezultate = new JTextArea(12, 65);
        rezultate.setEditable(false);
        rezultate.setLineWrap(true);
        rezultate.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(rezultate);
        add(scroll, BorderLayout.CENTER);

        btnGeci.addActionListener(e -> {
            try {
                String sezon = (String) listaSezon.getSelectedItem();
                double pretMax = Double.parseDouble(campPretMax.getText().trim());
                rezultate.setText(filtreazaGeci(vGeci, sezon, pretMax));
            } catch (NumberFormatException ex) {
                rezultate.setText("Introdu un pret maxim valid (ex: 600).");
            }
        });

        btnPaltoane.addActionListener(e -> {
            String material = (String) listaMaterial.getSelectedItem();
            boolean captusit = "Da".equals(listaCaptusit.getSelectedItem());
            rezultate.setText(filtreazaPaltoane(vPaltoane, material, captusit));
        });

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private String filtreazaGeci(Object[] v, String sezon, double pretMax) {
        String rezultat = "";
        for (Object obj : v) {
            if (obj instanceof Geaca) {
                Geaca g = (Geaca) obj;
                if (sezon.equalsIgnoreCase(g.getSezon()) && g.getPret() <= pretMax) {
                    rezultat += g + "\n";
                }
            }
        }
        return rezultat.isEmpty() ? "Nicio geaca nu respecta conditiile.\n" : rezultat;
    }

    private String filtreazaPaltoane(Object[] v, String material, boolean captusit) {
        String rezultat = "";
        for (Object obj : v) {
            if (obj instanceof Palton) {
                Palton p = (Palton) obj;
                if (material.equalsIgnoreCase(p.getMaterial()) && p.isCaptusit() == captusit) {
                    rezultat += p + "\n";
                }
            }
        }
        return rezultat.isEmpty() ? "Niciun palton nu respecta conditiile.\n" : rezultat;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GUIGeacaPalton(MainGeacaPalton.getVectorGeci(), MainGeacaPalton.getVectorPaltoane());
        });
    }
}