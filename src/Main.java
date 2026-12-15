import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.SwingUtilities;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.plaf.ColorUIResource;
import fusta_pantalon.MainFustaPantaloni;
import geaca_palton.GUIGeacaPalton;
import geaca_palton.MainGeacaPalton;
import pulovar_cardigan.MainPulovarCardigan;
import tricou_camasa.MainTricouCamasa;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> deschideMeniu());
    }

    private static void deschideMeniu() {
        ColorUIResource fundal = new ColorUIResource(Color.decode("#004146"));
        ColorUIResource textDeschis = new ColorUIResource(Color.decode("#EFF5F9"));
        Color culoareButon = Color.decode("#018076");
        Color accent = Color.decode("#03BFB5");
        UIManager.put("Panel.background", fundal);
        UIManager.put("RadioButton.background", fundal);
        UIManager.put("RadioButton.foreground", textDeschis);
        UIManager.put("Label.foreground", textDeschis);
        UIManager.put("Button.background", culoareButon);
        UIManager.put("Button.foreground", textDeschis);
        UIManager.put("TextField.background", textDeschis);
        UIManager.put("TextField.foreground", fundal);
        UIManager.put("TextArea.background", textDeschis);
        UIManager.put("TextArea.foreground", fundal);
        UIManager.put("ComboBox.background", textDeschis);
        UIManager.put("ComboBox.foreground", fundal);

        JFrame fereastra = new JFrame("Alege categoria de imbracaminte");
        fereastra.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JRadioButton tricouriCamasi = new JRadioButton("Tricouri si camasi");
        tricouriCamasi.setHorizontalAlignment(SwingConstants.CENTER);
        JRadioButton geciPaltoane = new JRadioButton("Geci si paltoane");
        geciPaltoane.setHorizontalAlignment(SwingConstants.CENTER);
        JRadioButton pulovereCardigane = new JRadioButton("Pulovere si cardigane");
        pulovereCardigane.setHorizontalAlignment(SwingConstants.CENTER);
        JRadioButton fustePantaloni = new JRadioButton("Fuste si pantaloni");
        fustePantaloni.setHorizontalAlignment(SwingConstants.CENTER);

        ButtonGroup categorii = new ButtonGroup();
        categorii.add(tricouriCamasi);
        categorii.add(geciPaltoane);
        categorii.add(pulovereCardigane);
        categorii.add(fustePantaloni);

        JPanel optiuni = new JPanel(new GridLayout(4, 1));
        optiuni.add(tricouriCamasi);
        optiuni.add(geciPaltoane);
        optiuni.add(pulovereCardigane);
        optiuni.add(fustePantaloni);

        JPanel panou = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 14));
        panou.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, accent));

        JButton deschide = new JButton("Deschide fereastra");
        deschide.setEnabled(false);
        tricouriCamasi.addActionListener(e -> deschide.setEnabled(true));
        geciPaltoane.addActionListener(e -> deschide.setEnabled(true));
        pulovereCardigane.addActionListener(e -> deschide.setEnabled(true));
        fustePantaloni.addActionListener(e -> deschide.setEnabled(true));
        deschide.addActionListener(e -> {
            if (tricouriCamasi.isSelected()) {
                MainTricouCamasa.deschideFereastra();
            } else if (geciPaltoane.isSelected()) {
                new GUIGeacaPalton(MainGeacaPalton.getVectorGeci(), MainGeacaPalton.getVectorPaltoane());
            } else if (pulovereCardigane.isSelected()) {
                MainPulovarCardigan.deschideFereastra();
            } else if (fustePantaloni.isSelected()) {
                MainFustaPantaloni.deschideFereastra();
            }
        });
        panou.add(deschide);

        fereastra.add(optiuni, BorderLayout.CENTER);
        fereastra.add(panou, BorderLayout.SOUTH);
        fereastra.getRootPane().setDefaultButton(deschide);
        fereastra.setSize(440, 300);
        fereastra.setLocationRelativeTo(null);
        fereastra.setVisible(true);
    }
}
