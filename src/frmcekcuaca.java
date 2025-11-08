import java.io.*;
import java.net.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import org.json.*;
import java.awt.event.*;
import javax.swing.ImageIcon;
import java.awt.Image;



public class frmcekcuaca extends javax.swing.JFrame {

    /**
     * Creates new form frmcekcuaca
     */
    public frmcekcuaca() {
        initComponents();
        setLocationRelativeTo(null);
        setTitle("Aplikasi Cek Cuaca Sederhana");
        initTable();
        addListeners();
    }


private void initTable() {
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Kota", "Suhu (°C)", "Kondisi"}, 0);
        tblDataCuaca.setModel(model);
    }

    private void addListeners() {
        btnCekCuaca.addActionListener(e -> cekCuaca());
        btnSimpanFavorit.addActionListener(e -> tambahFavorit());
        btnSimpanCSV.addActionListener(e -> simpanCSV());
        btnMuatData.addActionListener(e -> muatData());
        cmbKota.addItemListener(evt -> {
            if (evt.getStateChange() == ItemEvent.SELECTED) {
                txtKota.setText(cmbKota.getSelectedItem().toString());
            }
        });
    }

    // ================= LOGIKA PROGRAM ================= //

    private void cekCuaca() {
        try {
            String kota = txtKota.getText().trim();
            if (kota.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Masukkan nama kota terlebih dahulu!");
                return;
            }

            JSONObject data = WeatherService.getWeather(kota);
            double suhu = data.getJSONObject("main").getDouble("temp");
            String kondisi = data.getJSONArray("weather").getJSONObject(0).getString("main");

            lblSuhu.setText("Suhu: " + suhu + " °C");
            lblKondisi.setText("Kondisi: " + kondisi);

       // Ganti ikon berdasarkan kondisi (dengan ukuran disesuaikan)
        int w = lblIconCuaca.getWidth() > 0 ? lblIconCuaca.getWidth() : 100;
        int h = lblIconCuaca.getHeight() > 0 ? lblIconCuaca.getHeight() : 100;

        if (kondisi.equalsIgnoreCase("Clear")) {
            lblIconCuaca.setIcon(resizeIcon("icons/sunny.png", w, h));
        } else if (kondisi.equalsIgnoreCase("Clouds")) {
            lblIconCuaca.setIcon(resizeIcon("icons/cloud.png", w, h));
        } else if (kondisi.equalsIgnoreCase("Rain")) {
            lblIconCuaca.setIcon(resizeIcon("icons/rain.png", w, h));
        } else {
            lblIconCuaca.setIcon(resizeIcon("icons/other.png", w, h));
        }


            // Tambahkan ke tabel
            DefaultTableModel model = (DefaultTableModel) tblDataCuaca.getModel();
            model.addRow(new Object[]{kota, suhu, kondisi});

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil data cuaca!\n" + ex.getMessage());
        }
    }

    private void tambahFavorit() {
        String kota = txtKota.getText().trim();
        if (!kota.isEmpty()) {
            DefaultComboBoxModel<String> model = (DefaultComboBoxModel<String>) cmbKota.getModel();
            boolean exists = false;
            for (int i = 0; i < model.getSize(); i++) {
                if (model.getElementAt(i).equalsIgnoreCase(kota)) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                model.addElement(kota);
                JOptionPane.showMessageDialog(this, "Kota ditambahkan ke favorit!");
            } else {
                JOptionPane.showMessageDialog(this, "Kota sudah ada di favorit!");
            }
        }
    }

    private void simpanCSV() {
        try (FileWriter writer = new FileWriter("data_cuaca.csv", true)) {
            DefaultTableModel model = (DefaultTableModel) tblDataCuaca.getModel();
            for (int i = 0; i < model.getRowCount(); i++) {
                writer.append(model.getValueAt(i, 0).toString()).append(",")
                      .append(model.getValueAt(i, 1).toString()).append(",")
                      .append(model.getValueAt(i, 2).toString()).append("\n");
            }
            JOptionPane.showMessageDialog(this, "Data cuaca disimpan ke CSV!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan file CSV!");
        }
    }

    private void muatData() {
        try (BufferedReader br = new BufferedReader(new FileReader("data_cuaca.csv"))) {
            DefaultTableModel model = (DefaultTableModel) tblDataCuaca.getModel();
            model.setRowCount(0);
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                model.addRow(parts);
            }
            JOptionPane.showMessageDialog(this, "Data berhasil dimuat!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "File data_cuaca.csv tidak ditemukan!");
        }
    }
    
    // === Tambahkan method ini di dalam kelas frmcekcuaca ===
private ImageIcon resizeIcon(String path, int width, int height) {
    java.io.File file = new java.io.File(path);
    if (!file.exists()) {
        System.out.println("⚠️ File icon tidak ditemukan: " + path);
        return null;
    }
    ImageIcon icon = new ImageIcon(path);
    java.awt.Image img = icon.getImage();
    java.awt.Image resizedImage = img.getScaledInstance(width, height, java.awt.Image.SCALE_SMOOTH);
    return new ImageIcon(resizedImage);
}

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtKota = new javax.swing.JTextField();
        cmbKota = new javax.swing.JComboBox<>();
        btnCekCuaca = new javax.swing.JButton();
        btnSimpanFavorit = new javax.swing.JButton();
        lblSuhu = new javax.swing.JLabel();
        lblKondisi = new javax.swing.JLabel();
        lblIconCuaca = new javax.swing.JLabel();
        btnSimpanCSV = new javax.swing.JButton();
        btnMuatData = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDataCuaca = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(245, 241, 220));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblJudul.setText("Aplikasi Cek Cuaca ");

        jLabel3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel3.setText("Kota :");

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel4.setText("Lokasi Favorit :");

        cmbKota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbKotaActionPerformed(evt);
            }
        });

        btnCekCuaca.setBackground(new java.awt.Color(255, 128, 64));
        btnCekCuaca.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCekCuaca.setText("Cek Cuaca");

        btnSimpanFavorit.setBackground(new java.awt.Color(255, 128, 64));
        btnSimpanFavorit.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSimpanFavorit.setText("Tambah");

        lblSuhu.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblSuhu.setText("Suhu :");

        lblKondisi.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblKondisi.setText("Kondisi :");

        lblIconCuaca.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        btnSimpanCSV.setBackground(new java.awt.Color(0, 70, 255));
        btnSimpanCSV.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSimpanCSV.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpanCSV.setText("Simpan CSV");

        btnMuatData.setBackground(new java.awt.Color(0, 27, 183));
        btnMuatData.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnMuatData.setForeground(new java.awt.Color(255, 255, 255));
        btnMuatData.setText("Muat Data");

        tblDataCuaca.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblDataCuaca);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblKondisi)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel3)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(txtKota, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(lblSuhu, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnSimpanCSV)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel4)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmbKota, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                .addGap(39, 39, 39)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(btnSimpanFavorit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnCekCuaca, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblIconCuaca, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnMuatData, javax.swing.GroupLayout.DEFAULT_SIZE, 103, Short.MAX_VALUE)))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(123, 123, 123)
                        .addComponent(lblJudul)))
                .addContainerGap(19, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(lblJudul)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtKota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCekCuaca))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbKota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSimpanFavorit))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblSuhu)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblKondisi))
                    .addComponent(lblIconCuaca, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnMuatData)
                    .addComponent(btnSimpanCSV))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(107, 107, 107)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbKotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbKotaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbKotaActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(frmcekcuaca.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmcekcuaca.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmcekcuaca.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmcekcuaca.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmcekcuaca().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCekCuaca;
    private javax.swing.JButton btnMuatData;
    private javax.swing.JButton btnSimpanCSV;
    private javax.swing.JButton btnSimpanFavorit;
    private javax.swing.JComboBox<String> cmbKota;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblIconCuaca;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblKondisi;
    private javax.swing.JLabel lblSuhu;
    private javax.swing.JTable tblDataCuaca;
    private javax.swing.JTextField txtKota;
    // End of variables declaration//GEN-END:variables
}
