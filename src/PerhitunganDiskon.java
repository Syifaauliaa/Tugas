import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PerhitunganDiskon extends javax.swing.JFrame {

    public PerhitunganDiskon() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabelJudul = new javax.swing.JLabel();
        jPanelInput = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtHargaAsli = new javax.swing.JTextField();
        comboDiskon = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        sliderDiskon = new javax.swing.JSlider();
        jLabelSliderValue = new javax.swing.JLabel();
        jPanelHasil = new javax.swing.JPanel();
        lblHargaAkhir = new javax.swing.JLabel();
        lblHemat = new javax.swing.JLabel();
        jPanelTombol = new javax.swing.JPanel();
        btnHitung = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        btnHapusRiwayat = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtRiwayat = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Aplikasi Perhitungan Diskon Full");

        jPanel1.setBackground(new java.awt.Color(220, 240, 255));

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabelJudul.setForeground(new java.awt.Color(255, 102, 178));
        jLabelJudul.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelJudul.setText("Aplikasi Perhitungan Diskon Full");

        jPanelInput.setBackground(new java.awt.Color(235, 245, 255));
        jPanelInput.setBorder(javax.swing.BorderFactory.createTitledBorder("Input Data"));

        jLabel1.setText("Harga Asli (Rp):");

        jLabel2.setText("Pilih Diskon (%):");

        comboDiskon.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "5", "10", "15", "20", "25", "30", "40", "50" }));

        jLabel3.setText("Atur Diskon (Slider):");

        sliderDiskon.setMajorTickSpacing(10);
        sliderDiskon.setMaximum(50);
        sliderDiskon.setPaintLabels(true);
        sliderDiskon.setPaintTicks(true);
        sliderDiskon.addChangeListener(evt -> jLabelSliderValue.setText(sliderDiskon.getValue() + "%"));

        jLabelSliderValue.setText("10%");

        javax.swing.GroupLayout jPanelInputLayout = new javax.swing.GroupLayout(jPanelInput);
        jPanelInput.setLayout(jPanelInputLayout);
        jPanelInputLayout.setHorizontalGroup(
            jPanelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelInputLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelInputLayout.createSequentialGroup()
                        .addGroup(jPanelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtHargaAsli)
                            .addComponent(comboDiskon, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(sliderDiskon, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabelSliderValue))
                    .addContainerGap())
        );
        jPanelInputLayout.setVerticalGroup(
            jPanelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelInputLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtHargaAsli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(comboDiskon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3)
                    .addComponent(sliderDiskon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelSliderValue))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanelHasil.setBackground(new java.awt.Color(235, 245, 255));
        jPanelHasil.setBorder(javax.swing.BorderFactory.createTitledBorder("Hasil Perhitungan"));

        lblHargaAkhir.setText("Harga Akhir: -");
        lblHemat.setText("Total Hemat: -");

        javax.swing.GroupLayout jPanelHasilLayout = new javax.swing.GroupLayout(jPanelHasil);
        jPanelHasil.setLayout(jPanelHasilLayout);
        jPanelHasilLayout.setHorizontalGroup(
            jPanelHasilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelHasilLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelHasilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblHargaAkhir)
                    .addComponent(lblHemat))
                .addContainerGap(300, Short.MAX_VALUE))
        );
        jPanelHasilLayout.setVerticalGroup(
            jPanelHasilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelHasilLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblHargaAkhir)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblHemat)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanelTombol.setBackground(new java.awt.Color(220, 240, 255));

        btnHitung.setText("Hitung");
        btnReset.setText("Reset");
        btnHapusRiwayat.setText("Hapus Riwayat");

        btnHitung.addActionListener(evt -> hitungDiskon());
        btnReset.addActionListener(evt -> resetForm());
        btnHapusRiwayat.addActionListener(evt -> txtRiwayat.setText(""));

        javax.swing.GroupLayout jPanelTombolLayout = new javax.swing.GroupLayout(jPanelTombol);
        jPanelTombol.setLayout(jPanelTombolLayout);
        jPanelTombolLayout.setHorizontalGroup(
            jPanelTombolLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelTombolLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnHitung)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnReset)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnHapusRiwayat)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanelTombolLayout.setVerticalGroup(
            jPanelTombolLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelTombolLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelTombolLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHitung)
                    .addComponent(btnReset)
                    .addComponent(btnHapusRiwayat))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        txtRiwayat.setColumns(20);
        txtRiwayat.setRows(5);
        jScrollPane1.setViewportView(txtRiwayat);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabelJudul, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanelInput, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanelHasil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanelTombol, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jScrollPane1)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabelJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanelInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanelHasil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanelTombol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private void hitungDiskon() {
        try {
            double harga = Double.parseDouble(txtHargaAsli.getText());
            int diskonCombo = Integer.parseInt(comboDiskon.getSelectedItem().toString());
            int diskonSlider = sliderDiskon.getValue();
            double diskonAkhir = Math.max(diskonCombo, diskonSlider);
            double potongan = harga * diskonAkhir / 100;
            double hargaAkhir = harga - potongan;

            lblHargaAkhir.setText("Harga Akhir: Rp " + hargaAkhir);
            lblHemat.setText("Total Hemat: Rp " + potongan);
            txtRiwayat.append("Harga: Rp " + harga + " | Diskon: " + diskonAkhir + "% | Akhir: Rp " + hargaAkhir + "\n");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Input tidak valid!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        txtHargaAsli.setText("");
        comboDiskon.setSelectedIndex(0);
        sliderDiskon.setValue(10);
        lblHargaAkhir.setText("Harga Akhir: -");
        lblHemat.setText("Total Hemat: -");
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new PerhitunganDiskon().setVisible(true));
    }

    private javax.swing.JButton btnHapusRiwayat;
    private javax.swing.JButton btnHitung;
    private javax.swing.JButton btnReset;
    private javax.swing.JComboBox<String> comboDiskon;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JLabel jLabelSliderValue;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanelHasil;
    private javax.swing.JPanel jPanelInput;
    private javax.swing.JPanel jPanelTombol;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSlider sliderDiskon;
    private javax.swing.JTextField txtHargaAsli;
    private javax.swing.JTextArea txtRiwayat;
}
