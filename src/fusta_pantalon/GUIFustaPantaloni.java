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

        JComboBox<String> boxCroi = new JComboBox<>(new String[]{"clos", "evazat", "creion", "plisat"});
        JComboBox<String> boxFermoar = new JComboBox<>(new String[]{"Da", "Nu"});
        JButton btnF = new JButton("Fuste");

        JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p1.add(new JLabel("Croi:"));
        p1.add(boxCroi);
        p1.add(new JLabel("Fermoar:"));
        p1.add(boxFermoar);
        p1.add(btnF);

        JTextField campPret = new JTextField(6);
        JTextField campMat = new JTextField(8);
        JButton btnP = new JButton("Pantaloni");

        JPanel p2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p2.add(new JLabel("Pret max:"));
        p2.add(campPret);
        p2.add(new JLabel("Material:"));
        p2.add(campMat);
        p2.add(btnP);

        JPanel sus = new JPanel(new GridLayout(2, 1));
        sus.add(p1);
        sus.add(p2);
        add(sus, BorderLayout.NORTH);

        JTextArea afisaj = new JTextArea(10, 60);
        afisaj.setEditable(false);
        add(new JScrollPane(afisaj), BorderLayout.CENTER);

        btnF.addActionListener(e -> afisaj.setText(
                filtreazaFuste(fuste, (String) boxCroi.getSelectedItem(), "Da".equals(boxFermoar.getSelectedItem()))
        ));
        btnP.addActionListener(e -> {
            try {
                afisaj.setText(filtreazaPantaloni(pantaloni, Double.parseDouble(campPret.getText()), campMat.getText().trim()));
            } catch (NumberFormatException ex) {
                afisaj.setText("Pret invalid.");
            }
        });

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private String filtreazaFuste(Object[] v, String croi, boolean fermoar) {
        String s = "";
        for (Object o : v) {
            Fusta f = (Fusta) o;
            if (f.getTipCroi().equalsIgnoreCase(croi) && f.isCuFermoar() == fermoar) s += f + "\n";
        }
        return s.isEmpty() ? "Nicio fusta." : s;
    }

    private String filtreazaPantaloni(Object[] v, double pretMax, String mat) {
        String s = "";
        for (Object o : v) {
            Pantalon p = (Pantalon) o;
            if (p.getPret() <= pretMax && p.getMaterial().equalsIgnoreCase(mat)) s += p + "\n";
        }
        return s.isEmpty() ? "Niciun pantalon." : s;
    }
}



