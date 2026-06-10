import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class MataKuliah {

    protected double tugas;
    protected double kuis;
    protected double uts;
    protected double uas;

    public MataKuliah(double tugas, double kuis, double uts, double uas) {
        this.tugas = tugas;
        this.kuis = kuis;
        this.uts = uts;
        this.uas = uas;
    }

    public double hitungNilaiAkhir() {
        return 0;
    }
}

class Pemlan extends MataKuliah {

    public Pemlan(double tugas, double kuis, double uts, double uas) {
        super(tugas, kuis, uts, uas);
    }

    @Override
    public double hitungNilaiAkhir() {
        return (0.2 * tugas) + (0.2 * kuis)
                + (0.3 * uts) + (0.3 * uas);
    }
}

class ASD extends MataKuliah {

    public ASD(double tugas, double kuis, double uts, double uas) {
        super(tugas, kuis, uts, uas);
    }

    @Override
    public double hitungNilaiAkhir() {
        return (0.3 * tugas) + (0.1 * kuis)
                + (0.3 * uts) + (0.3 * uas);
    }
}

class Matkomlan extends MataKuliah {

    public Matkomlan(double tugas, double kuis, double uts, double uas) {
        super(tugas, kuis, uts, uas);
    }

    @Override
    public double hitungNilaiAkhir() {
        return (0.15 * tugas) + (0.25 * kuis)
                + (0.25 * uts) + (0.35 * uas);
    }
}

class Probstat extends MataKuliah {

    public Probstat(double tugas, double kuis, double uts, double uas) {
        super(tugas, kuis, uts, uas);
    }

    @Override
    public double hitungNilaiAkhir() {
        return (0.25 * tugas) + (0.25 * kuis)
                + (0.25 * uts) + (0.25 * uas);
    }
}

public class WilbertTugasGUI extends JFrame {

    private JRadioButton rbPemlan;
    private JRadioButton rbASD;
    private JRadioButton rbMatkomlan;
    private JRadioButton rbProbstat;

    private JTextField txtTugas;
    private JTextField txtKuis;
    private JTextField txtUTS;
    private JTextField txtUAS;
    private JTextField txtHasil;

    private JTextArea areaHasil;

    private JButton btnHitung;
    private JButton btnTampilkan;

    private double nilaiPemlan;
    private double nilaiASD;
    private double nilaiMatkomlan;
    private double nilaiProbstat;

    public WilbertTugasGUI() {

        setTitle("Program Hitung Nilai Akhir");
        setSize(450, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JLabel lblJudul = new JLabel("Hitung Nilai Akhir:");
        add(lblJudul);

        rbASD = new JRadioButton("ASD");
        rbPemlan = new JRadioButton("Pemlan");
        rbMatkomlan = new JRadioButton("Matkomlan");
        rbProbstat = new JRadioButton("Probstat");

        ButtonGroup bg = new ButtonGroup();
        bg.add(rbASD);
        bg.add(rbPemlan);
        bg.add(rbMatkomlan);
        bg.add(rbProbstat);

        add(rbASD);
        add(rbPemlan);
        add(rbMatkomlan);
        add(rbProbstat);

        txtTugas = new JTextField(10);
        txtKuis = new JTextField(10);
        txtUTS = new JTextField(10);
        txtUAS = new JTextField(10);

        txtHasil = new JTextField(10);
        txtHasil.setEditable(false);

        btnHitung = new JButton("Hitung");

        JPanel panelInput = new JPanel();
        panelInput.setLayout(new GridLayout(5, 2, 5, 5));

        panelInput.add(new JLabel("Tugas :"));
        panelInput.add(txtTugas);

        panelInput.add(new JLabel("Kuis :"));
        panelInput.add(txtKuis);

        panelInput.add(new JLabel("UTS :"));
        panelInput.add(txtUTS);

        panelInput.add(new JLabel("UAS :"));
        panelInput.add(txtUAS);

        panelInput.add(new JLabel("Hasil :"));

        JPanel panelHasil = new JPanel(new FlowLayout(FlowLayout.LEFT));

        panelHasil.add(txtHasil);
        panelHasil.add(btnHitung);

        panelInput.add(panelHasil);

        add(panelInput);

        areaHasil = new JTextArea(10, 25);
        areaHasil.setEditable(false);

        JScrollPane scroll = new JScrollPane(areaHasil);
        add(scroll);

        btnTampilkan = new JButton("Tampilkan Nilai Semua Matkul");
        add(btnTampilkan);

        ActionListener kosongkanField = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                txtTugas.setText("");
                txtKuis.setText("");
                txtUTS.setText("");
                txtUAS.setText("");
                txtHasil.setText("");
            }
        };

        rbPemlan.addActionListener(kosongkanField);
        rbASD.addActionListener(kosongkanField);
        rbMatkomlan.addActionListener(kosongkanField);
        rbProbstat.addActionListener(kosongkanField);

        btnHitung.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    double tugas =
                            Double.parseDouble(txtTugas.getText());

                    double kuis =
                            Double.parseDouble(txtKuis.getText());

                    double uts =
                            Double.parseDouble(txtUTS.getText());

                    double uas =
                            Double.parseDouble(txtUAS.getText());

                    double hasil = 0;

                    if (rbPemlan.isSelected()) {

                        Pemlan pemlan =
                                new Pemlan(tugas, kuis, uts, uas);

                        hasil = pemlan.hitungNilaiAkhir();
                        nilaiPemlan = hasil;

                    } else if (rbASD.isSelected()) {

                        ASD asd =
                                new ASD(tugas, kuis, uts, uas);

                        hasil = asd.hitungNilaiAkhir();
                        nilaiASD = hasil;

                    } else if (rbMatkomlan.isSelected()) {

                        Matkomlan matkomlan =
                                new Matkomlan(tugas, kuis, uts, uas);

                        hasil = matkomlan.hitungNilaiAkhir();
                        nilaiMatkomlan = hasil;

                    } else if (rbProbstat.isSelected()) {

                        Probstat probstat =
                                new Probstat(tugas, kuis, uts, uas);

                        hasil = probstat.hitungNilaiAkhir();
                        nilaiProbstat = hasil;

                    } else {

                        JOptionPane.showMessageDialog(
                                null,
                                "Pilih mata kuliah"
                        );
                        return;
                    }

                    txtHasil.setText(String.format("%.2f", hasil));

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Input harus angka"
                    );
                }
            }
        });

        btnTampilkan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                areaHasil.setText(
                        "HASIL NILAI SEMUA MATA KULIAH\n\n" +
                                "Pemlan : " + nilaiPemlan + "\n" +
                                "ASD : " + nilaiASD + "\n" +
                                "Matkomlan : " + nilaiMatkomlan + "\n" +
                                "Probstat : " + nilaiProbstat
                );
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new WilbertTugasGUI();
    }
}