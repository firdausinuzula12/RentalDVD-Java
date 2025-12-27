package rentaldvd;
    import javax.swing.JOptionPane;
    import java.sql.*;
    import java.util.*;
    import java.text.SimpleDateFormat;
    import javax.swing.table.DefaultTableModel;
    import rentaldvd.ConfigDB;

public class formTransaksi extends javax.swing.JFrame {
    //mendeklarasikan judul kolom, dan pemilihan table yang digunakan pada JTable.
    String judulPinjam[]={"No", "ID Pinjam", "Kode Film", "Tgl. Pinjam", "Tgl. Kembali", "Status", "Keterangan", "Denda"};
    int lebarPinjam[]={70, 120, 250, 110, 200, 120, 120, 120};
    String sqlPinjam="SELECT * FROM detail_pinjam ORDER BY IDPinjam DESC";
    DefaultTableModel List;
   
    
    public formTransaksi() {
        initComponents();
        txtIDPinjam.setText(generateIDPinjam());
        //untuk memposisikan di tengah layar
        this.setLocationRelativeTo(null);
        new ConfigDB().tampilTabel(judulPinjam, sqlPinjam, JTablePinjam);
        new ConfigDB().aturLebarKolom(JTablePinjam, lebarPinjam);
        List=new DefaultTableModel();
        JTableList.setModel(List);
        List.addColumn("ID Anggota");
        List.addColumn("Nama Anggota");
        List.addColumn("Kode Film");
        List.addColumn("Judul");
        
        // panggil kondisiAwal untuk set kondisi awal
        kondisiAwal(); 
    }
    
    private void kondisiAwal() {
       txtIDPinjam.setText(generateIDPinjam());
    
    // Kosongkan field
    txtIDAnggota.setText("");
    txtNamaAnggota.setText("");
    txtKodeFilm.setText("");
    txtJudul.setText("");
    txtTglPinjam.setDate(null);
    txtTglKembali.setDate(null);
    txtDenda.setText("0");
    txtIDDetailTransaksi.setText("-");
    cmbKet.setSelectedIndex(0);
    
    // Clear JTableList
    int rowCount = List.getRowCount();
    for (int i = rowCount - 1; i >= 0; i--) {
        List.removeRow(i);
    }
    
    // Set kondisi button untuk mode INPUT BARU
    btnBaru.setEnabled(true);
    btnTambah.setEnabled(true);
    btnPinjam.setEnabled(true);
    btnKembali.setEnabled(false);  // Disable di kondisi awal
    btnClear.setEnabled(true);
    
    // Aktifkan field input
    txtIDAnggota.setEnabled(true);
    txtKodeFilm.setEnabled(true);
    txtTglPinjam.setEnabled(true);
    txtTglKembali.setEnabled(true);
    cmbKet.setEnabled(true);
}
    
   // penomoran otomatis
    public String generateIDPinjam() {
        String kode = "P001";
        try{
            Statement st = (Statement) new ConfigDB().koneksi.createStatement();
            ResultSet rs = st.executeQuery("SELECT MAX(IDPinjam) FROM detail_pinjam");
            if (rs.next()) {
                String lastKode = rs.getString(1);
                if(lastKode != null) {
                    //Ambil angka setelah huruf A
                    int nomor = Integer.parseInt(lastKode.substring(1));
                    nomor++;
                    kode = String.format("P%03d", nomor); // hasil: P002, P003
                }
            }
        } catch (Exception e) {
            System.out.println("Error generate kode: "+ e.toString());
        }
        return kode;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtIDPinjam = new javax.swing.JTextField();
        txtIDAnggota = new javax.swing.JTextField();
        txtNamaAnggota = new javax.swing.JTextField();
        txtKodeFilm = new javax.swing.JTextField();
        txtJudul = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        cmbKet = new javax.swing.JComboBox<>();
        txtTglPinjam = new com.toedter.calendar.JDateChooser();
        txtTglKembali = new com.toedter.calendar.JDateChooser();
        btnTambah = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        btnPinjam = new javax.swing.JButton();
        btnKembali = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        JTableList = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        JTablePinjam = new javax.swing.JTable();
        jLabel9 = new javax.swing.JLabel();
        txtDenda = new javax.swing.JTextField();
        btnRefresh = new javax.swing.JButton();
        btnView = new javax.swing.JButton();
        txtIDDetailTransaksi = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        JLabel10 = new javax.swing.JLabel();
        btnBaru = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("ID Pinjam");

        jLabel2.setText("ID Anggota");

        jLabel3.setText("Nama Anggota");

        jLabel4.setText("Kode Film");

        jLabel5.setText("Judul Film");

        jLabel6.setText("Tanggal Pinjam");

        jLabel7.setText("Tanggal Kembali");

        jLabel8.setText("Keterangan");

        txtIDPinjam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIDPinjamActionPerformed(evt);
            }
        });

        txtIDAnggota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIDAnggotaActionPerformed(evt);
            }
        });
        txtIDAnggota.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtIDAnggotaKeyPressed(evt);
            }
        });

        txtKodeFilm.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtKodeFilmKeyPressed(evt);
            }
        });

        btnCari.setText("Cari Tunggakan");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        cmbKet.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pinjam ", "Perpanjang", "Kembali" }));

        txtTglPinjam.setDateFormatString("yyyy-MM-dd");

        txtTglKembali.setDateFormatString("yyyy-MM-dd");

        btnTambah.setText("Tambah");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        btnClear.setText("Clear");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });

        btnPinjam.setText("Proses Pinjam");
        btnPinjam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPinjamActionPerformed(evt);
            }
        });

        btnKembali.setText("Kembali/Perpanjang");
        btnKembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKembaliActionPerformed(evt);
            }
        });

        JTableList.setModel(new javax.swing.table.DefaultTableModel(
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
        JTableList.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JTableListMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(JTableList);

        JTablePinjam.setModel(new javax.swing.table.DefaultTableModel(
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
        JTablePinjam.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JTablePinjamMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(JTablePinjam);

        jLabel9.setText("Denda");

        txtDenda.setText("0");

        btnRefresh.setText("Refresh");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });

        btnView.setText("View Detail Peminjaman");
        btnView.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewActionPerformed(evt);
            }
        });

        txtIDDetailTransaksi.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel10.setText("Transaksi");

        JLabel10.setText("-");

        btnBaru.setText("Baru");
        btnBaru.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBaruActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel5)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3))
                        .addGap(38, 38, 38)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtKodeFilm, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNamaAnggota, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtIDPinjam)
                                    .addComponent(txtIDAnggota, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnCari))
                            .addComponent(txtJudul))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel8)
                                    .addComponent(jLabel6))
                                .addGap(84, 84, 84)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtTglKembali, javax.swing.GroupLayout.DEFAULT_SIZE, 225, Short.MAX_VALUE)
                                    .addComponent(txtTglPinjam, javax.swing.GroupLayout.DEFAULT_SIZE, 225, Short.MAX_VALUE)
                                    .addComponent(cmbKet, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(btnBaru)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnTambah)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnClear)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnPinjam)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(21, 21, 21))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnView)
                                .addGap(18, 18, 18)
                                .addComponent(btnRefresh)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 537, Short.MAX_VALUE)
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtDenda, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING))
                        .addContainerGap(21, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 986, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(JLabel10)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addGap(18, 18, 18)
                                .addComponent(txtIDDetailTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jLabel10))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(txtIDDetailTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtIDPinjam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(18, 18, 18))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(txtTglPinjam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtTglKembali, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(jLabel8))
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbKet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnTambah)
                            .addComponent(btnClear)
                            .addComponent(btnPinjam)
                            .addComponent(btnKembali)
                            .addComponent(btnBaru)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtIDAnggota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCari))
                        .addGap(9, 9, 9)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtNamaAnggota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtKodeFilm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtJudul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JLabel10)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnView)
                    .addComponent(btnRefresh)
                    .addComponent(jLabel9)
                    .addComponent(txtDenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtIDAnggotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIDAnggotaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIDAnggotaActionPerformed

    private void txtIDPinjamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIDPinjamActionPerformed
        // kode mencari ID Peminjaman
        new ConfigDB().cariData(judulPinjam, "SELECT * FROM detail_pinjam WHERE "
            + "IDPinjam='"+txtIDPinjam.getText()+"'", JTablePinjam);
        new ConfigDB().aturLebarKolom(JTablePinjam, lebarPinjam);   
    }//GEN-LAST:event_txtIDPinjamActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        // kode pencarian tunggakan yang belum dikembalikan 
        String SQL ="SELECT * FROM view_pinjam WHERE IDAnggota="
                +"'"+txtIDAnggota.getText()+"'AND status= 'FALSE' ";
        int jumlah=new ConfigDB().jumlahRecord(SQL);
        if(jumlah==0) {
            JOptionPane.showMessageDialog(null,"Tidak ada tunggakan Film "
                + "yang belum dikembalikan");
        }else {
            JOptionPane.showMessageDialog(null, "Ada "+String.valueOf(jumlah)+""
                + "tunggakan Film yang belum dikembalikan");            
        }
       // kondisiAwal();
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        // kode tambah data list film yang dipinjam 
        try{
            // Validasi input
            if(txtIDAnggota.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "ID Anggota belum diisi");
                txtIDAnggota.requestFocus();
                return;
            }
            if(txtKodeFilm.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Kode Film belum diisi");
                txtKodeFilm.requestFocus();
                return;
            }
            if(txtJudul.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Judul Film tidak ditemukan");
                return;
        }
            //Tambahkan ke list
            String isi[]={txtIDAnggota.getText(), txtNamaAnggota.getText(),
            txtKodeFilm.getText(),txtJudul.getText()};
            List.addRow(isi);
            
            // Reset field film saja, bukan semua
            txtKodeFilm.setText("");
            txtJudul.setText("");
            txtKodeFilm.requestFocus();
        }catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
       // kondisiAwal();
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        // kode untuk mengkosongkan inputan yang digunakan
        int jum =JTableList.getRowCount();
        for(int i = 0; i<jum; i++){
            List.removeRow(i);
        txtIDAnggota.setText(null);
        txtIDPinjam.setText(null);
        txtNamaAnggota.setText(null);
        txtKodeFilm.setText(null);
        txtJudul.setText(null);
        txtTglKembali.setDate(null);
        txtTglPinjam.setDate(null);
        txtDenda.setText("0");
        txtIDDetailTransaksi.setText("-");
        
        kondisiAwal();
        }
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnPinjamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPinjamActionPerformed
        // kode proses pinjam untuk menyimpan film ketabel yang disediakan 
       try{
        // Validasi: Cek apakah ada data di JTableList
        int jum = JTableList.getRowCount();
        if(jum == 0) {
            JOptionPane.showMessageDialog(null, "Belum ada film yang ditambahkan ke daftar!\nSilakan klik tombol 'Tambah' terlebih dahulu.");
            return;
        }
        
        // Validasi tanggal
        if(txtTglPinjam.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Tanggal Pinjam belum diisi");
            txtTglPinjam.requestFocus();
            return;
        }
        
        if(txtTglKembali.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Tanggal Kembali belum diisi");
            txtTglKembali.requestFocus();
            return;
        }
        
        // Ambil ID Anggota dari baris pertama JTableList
        String idAnggota = String.valueOf(JTableList.getValueAt(0, 0));
        
        // Simpan data ke tabel pinjam
        String SQLPinjam = "INSERT INTO pinjam VALUES('" + txtIDPinjam.getText() + 
                "','" + idAnggota + "','0')";
        new ConfigDB().simpanData(SQLPinjam);
        
        // Format tanggal
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String tglPinjam = dateFormat.format(txtTglPinjam.getDate());
        String tglKembali = dateFormat.format(txtTglKembali.getDate());
        
        // Simpan detail untuk setiap film di JTableList
        for(int i = 0; i < jum; i++) {
            String kodeFilm = String.valueOf(JTableList.getValueAt(i, 2));
            
            String SQLDetail = "INSERT INTO detail_pinjam VALUES ('0'," +
                    "'" + txtIDPinjam.getText() + "'," +
                    "'" + kodeFilm + "'," +
                    "'" + tglPinjam + "','" + tglKembali + "','0'," +
                    "'" + String.valueOf(cmbKet.getSelectedItem()) + "','0')";
            new ConfigDB().simpanData(SQLDetail);
        }
        
        // Refresh tabel
        new ConfigDB().tampilTabel(judulPinjam, sqlPinjam, JTablePinjam);
        new ConfigDB().aturLebarKolom(JTablePinjam, lebarPinjam);
        
        JOptionPane.showMessageDialog(null, "Proses peminjaman berhasil!\nTotal film: " + jum);
        
        // Reset form
        kondisiAwal();
        
    } catch (Exception e) { 
        JOptionPane.showMessageDialog(null, "Error saat proses pinjam: " + e.toString());
    }
    }//GEN-LAST:event_btnPinjamActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        // kode proses kembali atau perpanjang film yang dipinjam
        SimpleDateFormat p = new SimpleDateFormat("yyyy-MM-dd", 
            Locale.getDefault());
        String TGLPinjam = p.format(txtTglPinjam.getDate());
        SimpleDateFormat k = new SimpleDateFormat("yyyy-MM-dd", 
            Locale.getDefault());
        String TGLKembali = k.format(txtTglKembali.getDate());
        try{
            if(cmbKet.getSelectedItem()=="Kembali"){
                String SQL1="UPDATE detail_pinjam SET IDPinjam='"+txtIDPinjam.getText()+"',"
                    + "KodeFilm='"+txtKodeFilm.getText()+"', tgl_pinjam='"+TGLPinjam+"',"
                    + "tgl_kembali='"+TGLKembali+"',status='1', "
                    + "keterangan='"+String.valueOf(cmbKet.getSelectedItem())+"', "
                    + "denda='"+txtDenda.getText()+"'"
                    + "WHERE IDDetailPinjam='"+txtIDDetailTransaksi.getText()+"'";
                new ConfigDB().ubahData(SQL1);             
            }else {
                String SQL2="UPDATE detail_pinjam SET IDPinjam='"+txtIDPinjam.getText()+"',"
                    + "KodeFilm='"+txtKodeFilm.getText()+"', tgl_pinjam='"+TGLPinjam+"',"
                    + "tgl_kembali='"+TGLKembali+"',status='0', "
                    + "keterangan='"+String.valueOf(cmbKet.getSelectedItem())+"', "
                    + "denda='"+txtDenda.getText()+"'"
                    + "WHERE IDDetailPinjam='"+txtIDDetailTransaksi.getText()+"'";
                new ConfigDB().ubahData(SQL2);   
            }
            new ConfigDB().tampilTabel(judulPinjam, sqlPinjam, JTablePinjam);
            new ConfigDB().aturLebarKolom(JTablePinjam, lebarPinjam);
        }catch (Exception e) {  }
        
        //kondisiAwal();
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void btnViewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewActionPerformed
        // kode untuk menampilkan detail peminjaman dari anggota yang dilakukan
        new formView().setVisible(true);
    }//GEN-LAST:event_btnViewActionPerformed

    private void JTablePinjamMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JTablePinjamMouseClicked
        // kode untuk tampil data pada saat user klik baris pada table pinjam
       try{
        int i = JTablePinjam.getSelectedRow();
        
        // Ambil data dari tabel
        txtIDDetailTransaksi.setText(String.valueOf(JTablePinjam.getValueAt(i, 0)));
        txtIDPinjam.setText(String.valueOf(JTablePinjam.getValueAt(i, 1)));
        txtKodeFilm.setText(String.valueOf(JTablePinjam.getValueAt(i, 2)));
        cmbKet.setSelectedItem(String.valueOf(JTablePinjam.getValueAt(i, 6)));
        txtDenda.setText(String.valueOf(JTablePinjam.getValueAt(i, 7)));
        
        // Parse tanggal
        SimpleDateFormat dt = new SimpleDateFormat("yyyy-MM-dd");
        txtTglPinjam.setDate(dt.parse(String.valueOf(JTablePinjam.getValueAt(i, 3))));
        txtTglKembali.setDate(dt.parse(String.valueOf(JTablePinjam.getValueAt(i, 4))));
        
        // Ambil data dari database
        Statement st = new ConfigDB().koneksi.createStatement();
        
        // Ambil ID Anggota
        ResultSet rs = st.executeQuery("SELECT * FROM pinjam WHERE IDPinjam='" + txtIDPinjam.getText() + "'");
        if (rs.next()){
            txtIDAnggota.setText(rs.getString("IDAnggota"));
        }
        
        // Ambil Nama Anggota
        ResultSet ra = st.executeQuery("SELECT * FROM anggota WHERE IDAnggota='" + txtIDAnggota.getText() + "'");
        if (ra.next()){
            txtNamaAnggota.setText(ra.getString("nama"));
        }
        
        // Ambil Judul Film
        ResultSet rk = st.executeQuery("SELECT * FROM film WHERE KodeFilm='" + txtKodeFilm.getText() + "'");
        if (rk.next()){
            txtJudul.setText(rk.getString("Judul"));
        }
        
        // PENTING: Atur kondisi button untuk mode edit/kembali
        btnBaru.setEnabled(true);
        btnTambah.setEnabled(false);  // Disable saat mode edit
        btnPinjam.setEnabled(false);  // Disable saat mode edit
        btnKembali.setEnabled(true);  // Enable untuk proses kembali/perpanjang
        btnClear.setEnabled(true);
        
        // Disable field yang tidak boleh diedit
        txtIDAnggota.setEnabled(false);
        txtKodeFilm.setEnabled(false);
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_JTablePinjamMouseClicked

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        // kode refresh untuk menampilkan seluruh data pinjam setelah melakukan proses pencarian.
        new ConfigDB().tampilTabel(judulPinjam, sqlPinjam, JTablePinjam);
        new ConfigDB().aturLebarKolom(JTablePinjam, lebarPinjam);
        JOptionPane.showMessageDialog(null, "Table berhasil direfres!");
        
        //kondisiAwal();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void JTableListMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JTableListMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_JTableListMouseClicked

    private void txtKodeFilmKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtKodeFilmKeyPressed
        // TODO add your handling code here:
         try {
        String sql = "SELECT Judul FROM film WHERE KodeFilm='" + txtKodeFilm.getText() + "'";
        Statement st = new ConfigDB().koneksi.createStatement();
        ResultSet rs = st.executeQuery(sql);
        if (rs.next()) {
            txtJudul.setText(rs.getString("Judul"));
        } else {
            txtJudul.setText(""); // kalau kode film tidak ditemukan
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_txtKodeFilmKeyPressed

    private void txtIDAnggotaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtIDAnggotaKeyPressed
        try {
        String sql = "SELECT nama FROM anggota WHERE IDAnggota='" + txtIDAnggota.getText() + "'";
        Statement st = new ConfigDB().koneksi.createStatement();
        ResultSet rs = st.executeQuery(sql);
        if (rs.next()) {
            txtNamaAnggota.setText(rs.getString("Nama"));
        } else {
            txtNamaAnggota.setText(""); // kalau kode film tidak ditemukan
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_txtIDAnggotaKeyPressed

    private void btnBaruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBaruActionPerformed
        // TODO add your handling code here:
        // Panggil kondisiAwal untuk reset form dan generate ID baru
        kondisiAwal();
        JOptionPane.showMessageDialog(null, 
        "Form telah direset.\nID Pinjam baru: " + txtIDPinjam.getText());

    }//GEN-LAST:event_btnBaruActionPerformed
    
    public static void main(String args[]) {
      
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new formTransaksi().setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel JLabel10;
    private javax.swing.JTable JTableList;
    private javax.swing.JTable JTablePinjam;
    private javax.swing.JButton btnBaru;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnPinjam;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnView;
    private javax.swing.JComboBox<String> cmbKet;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField txtDenda;
    private javax.swing.JTextField txtIDAnggota;
    private javax.swing.JLabel txtIDDetailTransaksi;
    private javax.swing.JTextField txtIDPinjam;
    private javax.swing.JTextField txtJudul;
    private javax.swing.JTextField txtKodeFilm;
    private javax.swing.JTextField txtNamaAnggota;
    private com.toedter.calendar.JDateChooser txtTglKembali;
    private com.toedter.calendar.JDateChooser txtTglPinjam;
    // End of variables declaration//GEN-END:variables
}
