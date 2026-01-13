import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI {
    private JPanel main;
    private JTable tablica;
    private JTextField kwotaKredytuTextField;
    private JTextField oprocentowanieTextField;
    private JTextField okresTextField;
    private JRadioButton ratyRowneRadioButton;
    private JRadioButton ratyMalejaceRadioButton;
    private JPanel dolnyPanel;
    private JPanel srodkowyPanel;
    private JPanel gornyPanel;
    private JLabel wynikRatMiesiecznychLabel;
    private JLabel wynikCalkowityKosztKredytuLabel;
    private JScrollPane tablicaScrollPanel;
    private JButton obliczButton;

    public GUI() {
        obliczButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                DefaultTableModel defaultTableModel = new DefaultTableModel(new Object[] {"Numer raty", "Splacany kapital", "Odsetki", "Rata", "Pozostalo do splaty"}, 0);

                double oprocentowanieRoczne = Double.parseDouble(oprocentowanieTextField.getText());
                double kwotaKredytu = Double.parseDouble(kwotaKredytuTextField.getText());
                double okresKredytowania = Double.parseDouble(okresTextField.getText());

                double oprocentowanieMiesieczne = 1 + (oprocentowanieRoczne/100)/12;
                double saldo = kwotaKredytu;

                if(ratyRowneRadioButton.isSelected()) {
                    double rata = obliczRate(kwotaKredytu, oprocentowanieMiesieczne, okresKredytowania);
                    saldo = kwotaKredytu;

                    for (int i = 0; i < okresKredytowania; i++) {
                        double odsetki = saldo * (oprocentowanieMiesieczne - 1);
                        double splacanyKapital = rata - odsetki;
                        saldo -= splacanyKapital;
                        defaultTableModel.addRow(new Object[] {i,String.format("%.2f",splacanyKapital),String.format("%.2f",odsetki), String.format("%.2f", rata), String.format("%.2f", saldo)});
                    }

                    tablica.setModel(defaultTableModel);
                } else {
                    double splacanyKapital = kwotaKredytu/okresKredytowania;
                    for (int i = 0; i <= okresKredytowania; i++) {
                        double odsetki = saldo * (oprocentowanieMiesieczne - 1);
                        double rata = splacanyKapital + odsetki;
                        defaultTableModel.addRow(new Object[] {i,String.format("%.2f",splacanyKapital),String.format("%.2f",odsetki), String.format("%.2f", rata), String.format("%.2f", saldo)});


                        saldo -= splacanyKapital;
                    }
                    tablica.setModel(defaultTableModel);

                }

            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("GUI");
        frame.setContentPane(new GUI().main);
        Dimension d = new Dimension(600, 300);
        frame.setPreferredSize(d);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    public double obliczRate(double kwotaKredytu, double oprocentowanieMiesieczne, double okresKredytowania){

        return kwotaKredytu * ((Math.pow(oprocentowanieMiesieczne, okresKredytowania)*(oprocentowanieMiesieczne - 1))/(Math.pow(oprocentowanieMiesieczne, okresKredytowania) - 1));
    }
}
