package geaca_palton;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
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

        Color culoareFundal = Color.decode("#004146");
        Color culoareButon = Color.decode("#018076");
        Color culoareAccent = Color.decode("#03BFB5");
        Color culoareChenar = Color.decode("#949398");
        Color culoareText = Color.decode("#EFF5F9");

        getContentPane().setBackground(culoareFundal);

        JLabel lblSezon = new JLabel("Sezon:");
        lblSezon.setForeground(culoareText);
        JComboBox<String> listaSezon = new JComboBox<>(new String[]{"Iarna", "Toamna", "Primavara"});
        listaSezon.setBackground(culoareText);
        listaSezon.setForeground(culoareFundal);

        JLabel lblPret = new JLabel("Pret maxim:");
        lblPret.setForeground(culoareText);
        JTextField campPretMax = new JTextField(7);
        campPretMax.setBackground(culoareText);
        campPretMax.setForeground(culoareFundal);
        campPretMax.setBorder(BorderFactory.createLineBorder(culoareAccent, 1));

        JButton btnGeci = new JButton("Cauta geci");
        btnGeci.setBackground(culoareButon);
        btnGeci.setForeground(culoareText);
        btnGeci.setFocusPainted(false);
        btnGeci.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(culoareAccent, 1),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));

        JPanel randGeci = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        randGeci.setBackground(culoareFundal);
        randGeci.add(lblSezon);
        randGeci.add(listaSezon);
        randGeci.add(lblPret);
        randGeci.add(campPretMax);
        randGeci.add(btnGeci);

        JLabel lblMaterial = new JLabel("Material:");
        lblMaterial.setForeground(culoareText);
        JComboBox<String> listaMaterial = new JComboBox<>(new String[]{"Lana", "Stofa", "Casmir", "Poliester", "Amestec lana"});
        listaMaterial.setBackground(culoareText);
        listaMaterial.setForeground(culoareFundal);

        JLabel lblCaptusit = new JLabel("Captusit:");
        lblCaptusit.setForeground(culoareText);
        JComboBox<String> listaCaptusit = new JComboBox<>(new String[]{"Da", "Nu"});
        listaCaptusit.setBackground(culoareText);
        listaCaptusit.setForeground(culoareFundal);

        JButton btnPaltoane = new JButton("Cauta paltoane");
        btnPaltoane.setBackground(culoareButon);
        btnPaltoane.setForeground(culoareText);
        btnPaltoane.setFocusPainted(false);
        btnPaltoane.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(culoareAccent, 1),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));

        JPanel randPaltoane = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        randPaltoane.setBackground(culoareFundal);
        randPaltoane.add(lblMaterial);
        randPaltoane.add(listaMaterial);
        randPaltoane.add(lblCaptusit);
        randPaltoane.add(listaCaptusit);
        randPaltoane.add(btnPaltoane);

        JPanel filtre = new JPanel(new GridLayout(2, 1));
        filtre.setBackground(culoareFundal);
        filtre.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, culoareAccent));
        filtre.add(randGeci);
        filtre.add(randPaltoane);
        add(filtre, BorderLayout.NORTH);

        JTextArea rezultate = new JTextArea(12, 65);
        rezultate.setEditable(false);
        rezultate.setLineWrap(true);
        rezultate.setWrapStyleWord(true);
        rezultate.setBackground(culoareText);
        rezultate.setForeground(culoareFundal);
        rezultate.setFont(new Font("SansSerif", Font.PLAIN, 13));
        rezultate.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        JScrollPane scroll = new JScrollPane(rezultate);
        scroll.setBorder(BorderFactory.createLineBorder(culoareChenar, 1));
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