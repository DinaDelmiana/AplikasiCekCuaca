
import java.awt.Image;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;




public class CekCuacaFrame extends javax.swing.JFrame {
    private DefaultTableModel model;
    private CuacaData dataTerakhir;
    private final String FAVORIT_FILE = "favorit.txt";


    public CekCuacaFrame() {
        initComponents();
        setLocationRelativeTo(null);
        setTitle("Aplikasi Cek Cuaca");
        initTable();
        loadRiwayat();
        loadFavorit();
        
        // mengatur label menjadi tidak terlihat
    IsiKelembaban.setText("");
    IsiTekanan.setText("");
    IsiKecAngin.setText("");
    IsiJarakPandang.setText("");
    lblSuhu.setText("");
    lblDeskripsi.setText("");

    }
    
    // Load daftar kota favorit dari file saat program dibuka
private void loadFavorit() {
    try {
        java.io.File file = new java.io.File(FAVORIT_FILE);
        if (!file.exists()) {
            file.createNewFile();
        }
        java.util.Scanner scanner = new java.util.Scanner(file);
        cmbFavorit.removeAllItems();
        while (scanner.hasNextLine()) {
            String kota = scanner.nextLine().trim();
            if (!kota.isEmpty()) {
                cmbFavorit.addItem(kota);
            }
        }
        scanner.close();
    } catch (Exception e) {
        System.out.println("Gagal memuat favorit: " + e.getMessage());
    }
}

// Simpan kota ke file favorit
private void simpanFavorit(String kota) {
    try {
        java.io.FileWriter writer = new java.io.FileWriter(FAVORIT_FILE, true);
        writer.write(kota + "\n");
        writer.close();
        cmbFavorit.addItem(kota);
        javax.swing.JOptionPane.showMessageDialog(this, 
            kota + " telah ditambahkan ke daftar favorit!");
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, 
            "Gagal menyimpan favorit: " + e.getMessage());
    }
}

    
    private void initTable() {
        model = new DefaultTableModel(
        new String[]{"Kota", "Suhu", "Deskripsi", "Kelembaban", "Kecepatan Angin", "Tekanan", "Jarak Pandang", "Waktu"}, 
        0
    );
    TblRiwayat.setModel(model);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtKota = new javax.swing.JTextField();
        cmbFavorit = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        lblTekanan = new javax.swing.JLabel();
        IsiTekanan = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        lblKelembaban = new javax.swing.JLabel();
        IsiKelembaban = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        lblKecAngin = new javax.swing.JLabel();
        IsiKecAngin = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        lblJarakPandang = new javax.swing.JLabel();
        IsiJarakPandang = new javax.swing.JLabel();
        lblWaktu = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        lblSuhu = new javax.swing.JLabel();
        lblDeskripsi = new javax.swing.JLabel();
        btnCek = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        TblRiwayat = new javax.swing.JTable();
        btnSimpan = new javax.swing.JButton();
        bntFavorit = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        lblIconCuaca = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 248, 234));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setText("Aplikasi Cek Cuaca");
        jPanel1.add(jLabel1);

        getContentPane().add(jPanel1, java.awt.BorderLayout.NORTH);

        jPanel2.setBackground(new java.awt.Color(158, 118, 118));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Nama Kota");

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Atau Pilih Favorit");

        txtKota.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N

        cmbFavorit.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        cmbFavorit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbFavoritActionPerformed(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(234, 199, 199));

        jPanel4.setBackground(new java.awt.Color(234, 224, 218));

        lblTekanan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTekanan.setText("Tekanan");

        IsiTekanan.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        IsiTekanan.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        IsiTekanan.setText("IsiTekanan");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(77, 77, 77)
                .addComponent(lblTekanan)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(40, Short.MAX_VALUE)
                .addComponent(IsiTekanan, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(9, Short.MAX_VALUE)
                .addComponent(IsiTekanan, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTekanan)
                .addContainerGap())
        );

        jPanel5.setBackground(new java.awt.Color(234, 224, 218));
        jPanel5.setPreferredSize(new java.awt.Dimension(78, 75));

        lblKelembaban.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblKelembaban.setText("Kelembaban");

        IsiKelembaban.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        IsiKelembaban.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        IsiKelembaban.setText("IsiKelembaban");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addComponent(lblKelembaban)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(IsiKelembaban, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(IsiKelembaban, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblKelembaban)
                .addContainerGap())
        );

        jPanel6.setBackground(new java.awt.Color(234, 224, 218));
        jPanel6.setPreferredSize(new java.awt.Dimension(78, 75));

        lblKecAngin.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblKecAngin.setText("Kecepatan Angin");

        IsiKecAngin.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        IsiKecAngin.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        IsiKecAngin.setText("IsiKecAngin");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblKecAngin)
                .addGap(43, 43, 43))
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(IsiKecAngin, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(IsiKecAngin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblKecAngin)
                .addContainerGap())
        );

        jPanel7.setBackground(new java.awt.Color(234, 224, 218));
        jPanel7.setPreferredSize(new java.awt.Dimension(78, 75));

        lblJarakPandang.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblJarakPandang.setText("Jarak Pandang");

        IsiJarakPandang.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        IsiJarakPandang.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        IsiJarakPandang.setText("IsiJarakPandang");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblJarakPandang)
                .addGap(49, 49, 49))
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(IsiJarakPandang, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(IsiJarakPandang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblJarakPandang)
                .addContainerGap())
        );

        lblWaktu.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblWaktu.setText("Waktu");

        jPanel10.setBackground(new java.awt.Color(234, 224, 218));

        lblSuhu.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        lblSuhu.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSuhu.setText("Suhu");

        lblDeskripsi.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        lblDeskripsi.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDeskripsi.setText("Deskripsi");

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addGap(71, 71, 71)
                        .addComponent(lblDeskripsi, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addGap(91, 91, 91)
                        .addComponent(lblSuhu, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(79, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblSuhu, javax.swing.GroupLayout.DEFAULT_SIZE, 53, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDeskripsi)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(lblWaktu)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGap(18, 18, 18)
                            .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                            .addGap(18, 18, 18)
                            .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblWaktu)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(15, 15, 15)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(49, 49, 49))
        );

        btnCek.setBackground(new java.awt.Color(248, 237, 227));
        btnCek.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCek.setText("Cek Cuaca");
        btnCek.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCekActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(248, 237, 227));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setText("Export CSV");

        TblRiwayat.setBackground(new java.awt.Color(247, 245, 235));
        TblRiwayat.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        TblRiwayat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Kota", "Suhu", "Deskripsi", "Kelembaban", "Kecepatan Angin", "Tekanan", "Waktu"
            }
        ));
        jScrollPane2.setViewportView(TblRiwayat);

        btnSimpan.setBackground(new java.awt.Color(248, 237, 227));
        btnSimpan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        bntFavorit.setBackground(new java.awt.Color(248, 237, 227));
        bntFavorit.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        bntFavorit.setText("Favorit");
        bntFavorit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bntFavoritActionPerformed(evt);
            }
        });

        btnReset.setBackground(new java.awt.Color(248, 237, 227));
        btnReset.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        lblIconCuaca.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        lblIconCuaca.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblIconCuaca.setText("icon");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButton2)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel2)
                                    .addComponent(btnSimpan))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(cmbFavorit, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 41, Short.MAX_VALUE)
                                        .addComponent(btnCek))
                                    .addComponent(txtKota, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(bntFavorit)
                                        .addGap(38, 38, 38)
                                        .addComponent(btnReset))))
                            .addComponent(lblIconCuaca, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(69, 69, 69)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 896, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(32, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(39, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabel2))
                            .addComponent(txtKota, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(cmbFavorit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCek))
                        .addGap(45, 45, 45)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSimpan)
                            .addComponent(bntFavorit)
                            .addComponent(btnReset))
                        .addGap(35, 35, 35)
                        .addComponent(lblIconCuaca, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 317, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 22, Short.MAX_VALUE)))
                .addGap(37, 37, 37)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton2)
                .addGap(15, 15, 15))
        );

        getContentPane().add(jPanel2, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCekActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCekActionPerformed
    

    String kota = txtKota.getText();
    CuacaData data = CekCuacaHelper.getDataCuaca(kota);

  

    if (data != null) {
        dataTerakhir = data; // simpan data terakhir agar tombol Simpan bisa bekerja

        // Tampilkan ke label
        lblSuhu.setText(data.getSuhu() + "°C");
        lblDeskripsi.setText(data.getDeskripsi());
        IsiKelembaban.setText(data.getKelembaban() + "%");
        IsiKecAngin.setText(data.getKecepatanAngin() + " m/s");
        IsiTekanan.setText(data.getTekanan() + " hPa");
        IsiJarakPandang.setText(data.getJarakPandang() + " km");
        lblWaktu.setText(data.getWaktu());

        // ✅ Tambahkan dua baris ini
       
        muatRiwayatKeTabel();

    } 
    
    
    
    
    }//GEN-LAST:event_btnCekActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
            if (dataTerakhir == null) {
            JOptionPane.showMessageDialog(this, "Belum ada data cuaca untuk disimpan!");
            return;
        }
        simpanRiwayat(dataTerakhir);
        muatRiwayatKeTabel();
        JOptionPane.showMessageDialog(this, "Data cuaca berhasil disimpan ke riwayat!");
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void bntFavoritActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntFavoritActionPerformed
    String kota = txtKota.getText().trim();
    if (kota.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, 
            "Masukkan nama kota terlebih dahulu!");
    } else {
        simpanFavorit(kota);
    }
    }//GEN-LAST:event_bntFavoritActionPerformed

    private void cmbFavoritActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFavoritActionPerformed
    String kota = (String) cmbFavorit.getSelectedItem();
        if (kota != null) {
        txtKota.setText(kota);
    }
    }//GEN-LAST:event_cmbFavoritActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        txtKota.setText("");
        IsiKelembaban.setText("");
        IsiTekanan.setText("");
        IsiKecAngin.setText("");
        IsiJarakPandang.setText("");
        
    }//GEN-LAST:event_btnResetActionPerformed

private void simpanRiwayat(CuacaData data) {
    try (FileWriter fw = new FileWriter("riwayat.csv", true)) {
        fw.write(escapeCsv(data.getKota()) + "," +
                 escapeCsv(data.getSuhu() + "°C") + "," +
                 escapeCsv(data.getDeskripsi()) + "," +
                 escapeCsv(data.getKelembaban() + "%") + "," +
                 escapeCsv(data.getKecepatanAngin() + " m/s") + "," +
                 escapeCsv(data.getTekanan() + " hPa") + "," +
                 escapeCsv(data.getJarakPandang() + " km") + "," +
                 escapeCsv(data.getWaktu()) + "\n");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal menyimpan data: " + e.getMessage());
    }
}


    
     
private void muatRiwayatKeTabel() {
    model.setRowCount(0); // hapus data lama dulu
    File f = new File("riwayat.csv");
    if (!f.exists()) {
        return; // biarkan kosong tanpa pesan
    }

    try (BufferedReader br = new BufferedReader(new FileReader(f))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",", -1);
            if (parts.length >= 8) {
                model.addRow(new Object[]{
                    parts[0], // Kota
                    parts[1], // Suhu
                    parts[2], // Deskripsi
                    parts[3], // Kelembaban
                    parts[4], // Kecepatan Angin
                    parts[5], // Tekanan
                    parts[6], // Jarak Pandang
                    parts[7]  // Waktu
                });
            }
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
    }
}

        
        // alias agar constructor tetap memanggil loadRiwayat()
    private void loadRiwayat() {
        muatRiwayatKeTabel();
    }
    
    

    // helper kecil untuk escape CSV simpel (tutup string dengan quotes jika perlu)
    private String escapeCsv(String s) {
        if (s == null) return "";
        if (s.contains(",") || s.contains("\"") || s.contains("\n")) {
            s = s.replace("\"", "\"\"");
            return "\"" + s + "\"";
        }
        return s;
    }
    



    

    
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CekCuacaFrame().setVisible(true);
            }
        });
        
    }
    

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel IsiJarakPandang;
    private javax.swing.JLabel IsiKecAngin;
    private javax.swing.JLabel IsiKelembaban;
    private javax.swing.JLabel IsiTekanan;
    private javax.swing.JTable TblRiwayat;
    private javax.swing.JButton bntFavorit;
    private javax.swing.JButton btnCek;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JComboBox<String> cmbFavorit;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblDeskripsi;
    private javax.swing.JLabel lblIconCuaca;
    private javax.swing.JLabel lblJarakPandang;
    private javax.swing.JLabel lblKecAngin;
    private javax.swing.JLabel lblKelembaban;
    private javax.swing.JLabel lblSuhu;
    private javax.swing.JLabel lblTekanan;
    private javax.swing.JLabel lblWaktu;
    private javax.swing.JTextField txtKota;
    // End of variables declaration//GEN-END:variables
}
