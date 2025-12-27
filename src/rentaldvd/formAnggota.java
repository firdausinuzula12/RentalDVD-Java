package rentaldvd;

  import java.awt.event.KeyEvent;
  import javax.swing.JOptionPane; // membuat pesan dialog
  import java.sql.*; // untuk menampilkan data dari perintah
  import java.util.*;
  import java.text.SimpleDateFormat;
  import rentaldvd.ConfigDB;

public class formAnggota extends javax.swing.JFrame {
    //method yang digunakan untuk mendaklarasikan judul kolom
    String judulKolom[]={"ID Anggota","Nama Anggota","Tempat Lahir","Tanggal Lahir","Jenis Kelamin","Status", "Alamat","Telp"};
    String sqlAnggota="SELECT * FROM anggota";
    int lebarKolom[]={120,200,150,100,200,200,100};
    
    private void kondisiAwal() {
        btnSimpan.setText("Tambah");
        //Aktifkan hanya tombol Tambah dan keluar
        btnSimpan.setEnabled(true);
        btnKeluar.setEnabled(true);
        //Tombol lain mati
        btnUbah.setEnabled(false);
        btnHapus.setEnabled(false);
        btnClear.setEnabled(false);
        
           //Nonaktifkan field input
        txtNama.setEnabled(false);
        txtTempat.setEnabled(false);
        txtTGL.setEnabled(false);
        txtAlamat.setEnabled(false);
        txtTelp.setEnabled(false);
        cmbJKL.setEnabled(false);
        cmbStatus.setEnabled(false);
        
    }
    
    public formAnggota() {
        initComponents();
        txtID.setText(generateIDAnggota());
      //untuk memposisikan form ditengah layar 
        this.setLocationRelativeTo(null);
        new ConfigDB().tampilTabel(judulKolom, sqlAnggota, JTableAnggota);
        new ConfigDB().aturLebarKolom(JTableAnggota, lebarKolom);
    }
    
    public String generateIDAnggota() {
        String kode = "A001";
        try{
            Statement st = (Statement) new ConfigDB().koneksi.createStatement();
            ResultSet rs = st.executeQuery("SELECT MAX(IDAnggota) FROM anggota");
            if (rs.next()) {
                String lastKode = rs.getString(1);
                if(lastKode != null) {
                    //Ambil angka setelah huruf A
                    int nomor = Integer.parseInt(lastKode.substring(1));
                    nomor++;
                    kode = String.format("A%03d", nomor); // hasil: F002, F003
                }
            }
        } catch (Exception e) {
            System.out.println("Error generate kode: "+ e.toString());
        }
        return kode;
    }
    
     private void clearForm() {
        txtNama.setText(null);
        txtTempat.setText(null);
        txtTGL.setDate(null);
        txtAlamat.setText(null);
        txtTelp.setText(null);
        txtID.requestFocus();
        cmbJKL.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
    }

       
      
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        txtNama = new javax.swing.JTextField();
        txtTempat = new javax.swing.JTextField();
        cmbJKL = new javax.swing.JComboBox<>();
        cmbStatus = new javax.swing.JComboBox<>();
        txtAlamat = new javax.swing.JTextField();
        txtTelp = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        JTableAnggota = new javax.swing.JTable();
        jLabel9 = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnRefresh = new javax.swing.JButton();
        txtTGL = new com.toedter.calendar.JDateChooser();
        btnKeluar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("ID Anggota");

        jLabel2.setText("Nama Lengkap ");

        jLabel3.setText("Tempat Lahir");

        jLabel4.setText("Tanggal Lahir");

        jLabel5.setText("Jenis Kelamin");

        jLabel6.setText("Status");

        jLabel7.setText("Alamat");

        jLabel8.setText("Telp");

        txtID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIDActionPerformed(evt);
            }
        });

        txtNama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNamaActionPerformed(evt);
            }
        });

        cmbJKL.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<- Pilih Data ->", "Laki-laki", "Perempuan" }));

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<-Pilih Data->", "Mahasiswa", "Pelajar", "PNS", "Swasta", "Wiraswasta", " " }));

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setText("hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnClear.setText("Clear");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });

        JTableAnggota.setModel(new javax.swing.table.DefaultTableModel(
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
        JTableAnggota.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JTableAnggotaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(JTableAnggota);

        jLabel9.setText("Pencarian Nama Anggota ");

        txtCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCariActionPerformed(evt);
            }
        });
        txtCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCariKeyPressed(evt);
            }
        });

        btnRefresh.setText("Refresh");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });

        txtTGL.setDateFormatString("yyyy-MM-dd");
        txtTGL.setMaxSelectableDate(new java.util.Date(253370743272000L));

        btnKeluar.setText("Keluar");
        btnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeluarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel8))
                                .addGap(43, 43, 43)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(txtAlamat, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtTempat, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtNama, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtID, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtTelp, javax.swing.GroupLayout.DEFAULT_SIZE, 325, Short.MAX_VALUE))
                                        .addGap(28, 28, 28)
                                        .addComponent(btnSimpan)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnUbah)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnHapus)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnClear))
                                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTGL, javax.swing.GroupLayout.PREFERRED_SIZE, 319, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbJKL, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 342, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(41, 41, 41)
                                .addComponent(btnRefresh)
                                .addGap(34, 34, 34)
                                .addComponent(btnKeluar)))
                        .addGap(0, 78, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtID, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtTempat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(txtTGL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(cmbJKL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtTelp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSimpan)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus)
                    .addComponent(btnClear))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRefresh)
                    .addComponent(btnKeluar))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIDActionPerformed
       
    }//GEN-LAST:event_txtIDActionPerformed

    private void txtNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        // TODO add your handling code here:
        txtID.setText(null);
        txtNama.setText(null);
        txtTGL.setDate(null);
        txtTempat.setText(null);
        txtTelp.setText(null);
        txtAlamat.setText(null);
        txtID.requestFocus();
        cmbJKL.setSelectedItem(String.valueOf(".: Pilih Data :."));
        cmbStatus.setSelectedItem(String.valueOf(".: Pilih Data :."));
        
         //reset form
            clearForm();
            kondisiAwal(); //balik ke kondisi awal
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        // TODO add your handling code here:
        new ConfigDB().tampilTabel(judulKolom, sqlAnggota, JTableAnggota);
        new ConfigDB().aturLebarKolom(JTableAnggota, lebarKolom);
        
         //reset form
            clearForm();
            kondisiAwal(); //balik ke kondisi awal
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
        if(btnSimpan.getText().equals("Tambah")) {
        //ubah tombol jadi simpan
        btnSimpan.setText("Simpan");
        
        //Aktifkan field input
        txtNama.setEnabled(true);
        txtTempat.setEnabled(true);
        txtTGL.setEnabled(true);
        txtAlamat.setEnabled(true);
        txtTelp.setEnabled(true);
        cmbJKL.setEnabled(true);
        cmbStatus.setEnabled(true);
        
        //Auto generate Kode film
        txtID.setText(generateIDAnggota());
        txtID.setEnabled(false); //kode otomatis, tidak bisa di edit
        txtNama.requestFocus();
    } else{
        
        //Simpan data kode 
        try {if (txtID.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "ID Anggota belum diisi");
                txtID.requestFocus();
            } else if(txtNama.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "Nama Anggota belum diisi");
                txtNama.requestFocus();
            }else if(txtTempat.getText().isEmpty()){
                JOptionPane.showMessageDialog(null,"Tempat Lahir Anggota belum diisi");
                txtTempat.requestFocus();
            }else if(String.valueOf(cmbJKL.getSelectedItem())
                ==".:Pilih Jenis Kelamin :."){
                JOptionPane.showMessageDialog(null, "Jenis Kelamin belum diisi");
                cmbJKL.requestFocus();
            }else if(String.valueOf(cmbStatus.getSelectedItem())
                ==".:Pilih Status :."){
                JOptionPane.showMessageDialog(null, "Status belum diisi");
                cmbStatus.requestFocus();
            }else
            if(txtAlamat.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null,"Alamat Anggota belum diisi");
                txtAlamat.requestFocus();
            }else
            if(txtTelp.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null,"Nomor Telephone Anggota belum diisi");
                txtTelp.requestFocus();
            }else if(new ConfigDB().duplikasiData("anggota", "IDAnggota", 
                    txtID.getText())==true) {
                JOptionPane.showMessageDialog(null,"ID Anggota sudah terdaftar");
                Statement st = new ConfigDB().koneksi.createStatement();
                ResultSet rs = st.executeQuery("SELECT*FROM anggota WHERE IDAnggota='"+txtID.getText()+"'");
                if(rs.next()) {
                    txtNama.setText(rs.getString("nama"));
                    txtTempat.setText(rs.getString("tempat_lahir"));
                    SimpleDateFormat dt = new SimpleDateFormat("yyyy-MM-dd");
                    txtTGL.setDate(dt.parse(rs.getString("tgl_lahir")));
                    cmbJKL.setSelectedItem(String.valueOf(rs.getString("jkl")));
                    cmbStatus.setSelectedItem(String.valueOf(rs.getString("status")));
                    txtAlamat.setText(rs.getString("alamat"));
                    txtTelp.setText(rs.getString("tlp"));
                }
            }
            else{
               SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
               String TGL =sdf.format(txtTGL.getDate());
               String SQL ="INSERT INTO anggota VALUES ('"
                       +txtID.getText()+"',"
                       +"'"+txtNama.getText()+"','"
                       +txtTempat.getText()+"','"
                       +TGL+"','"+String.valueOf(cmbJKL.getSelectedItem())+"','"
                       +String.valueOf(cmbStatus.getSelectedItem())+"','"
                       +txtAlamat.getText()+"','"
                       +txtTelp.getText()+"')";
               new ConfigDB().simpanData(SQL);
               new ConfigDB().tampilTabel(judulKolom, sqlAnggota, JTableAnggota);
               new ConfigDB().aturLebarKolom(JTableAnggota, lebarKolom);
               
               
                //reset form
            clearForm();
            kondisiAwal(); //balik ke kondisi awal
            }
        } catch (Exception e) {
            System.out.print(e.toString());
        }
        
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        // TODO add your handling code here:
        try{
            if (
                 (txtID.getText().isEmpty())&&
                 (txtNama.getText().isEmpty())&&
                 (txtTempat.getText().isEmpty())&& 
                 (txtTGL.getDate().equals(null))&&
                 (txtAlamat.getText().isEmpty())&& 
                 (txtTelp.getText().isEmpty())&&
                 (String.valueOf(cmbJKL.getSelectedItem())== ".:Pilih Jenis Kelamin :.") &&
                 (String.valueOf(cmbStatus.getSelectedItem())== ".:Pilih Status :."))
            {
                JOptionPane.showMessageDialog(null,"Silahkan pilih data sebelum proses ubah ");
                JTableAnggota.requestFocus();
            }else{
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                String TGL = sdf.format(txtTGL.getDate());
                String SQL="UPDATE anggota SET nama="
                        +"'"+txtNama.getText()+"'," // + digunakan untuk mengnyambungkan dengan method
                        + "Tempat_lahir='"+txtTempat.getText()+"',"
                        + "tgl_lahir='"+TGL+"',"
                        + "jkl='"+String.valueOf(cmbJKL.getSelectedItem())+"',"
                        + "status='"+String.valueOf(cmbStatus.getSelectedItem())+"',"
                        + "alamat='"+txtAlamat.getText()+"',"
                        + "telp='"+txtTelp.getText()+"' "
                        + "WHERE IDAnggota='"+txtID.getText()+"'";
                new ConfigDB().ubahData(SQL);
                new ConfigDB().tampilTabel(judulKolom, sqlAnggota, JTableAnggota);
                new ConfigDB().aturLebarKolom(JTableAnggota, lebarKolom);
                
                 //reset form
            clearForm();
            kondisiAwal(); //balik ke kondisi awal
            }     
        }
        catch (Exception e) {
            System.out.print(e.toString());
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // TODO add your handling code here:
        try{
            if(
                (txtID.getText().isEmpty()) &&(txtNama.getText().isEmpty())
                && (txtTempat.getText().isEmpty())
                && (txtTGL.getDate().equals(null))
                && (txtAlamat.getText().isEmpty())
                && (txtTelp.getText().isEmpty())
                && (String.valueOf(cmbJKL.getSelectedItem())
                        ==".: Pilih Data :.")
                && (String.valueOf(cmbStatus.getSelectedItem())
                        ==".: Pilih Data :.")
                ) {
                JOptionPane.showMessageDialog(null,"Silahkan Pilih " +"data sebelum proses hapus ");
                JTableAnggota.requestFocus();
            }else{
                String SQL="DELETE FROM anggota WHERE IDAnggota="
                  +"'"+txtID.getText()+"'";
                new ConfigDB().ubahData(SQL);
                new ConfigDB().tampilTabel(judulKolom, sqlAnggota, JTableAnggota);
                new ConfigDB().aturLebarKolom(JTableAnggota, lebarKolom);
                
                 //reset form
            clearForm();
            kondisiAwal(); //balik ke kondisi awal
            }   
        
        }catch (Exception e) {
            System.out.print(e.toString());}
    }//GEN-LAST:event_btnHapusActionPerformed

    private void txtCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCariKeyPressed
        // mencari dengan getText
        try {
            String SQL="SELECT * FROM anggota WHERE nama like "
                    +"'%"+txtCari.getText()+"%'";
            new ConfigDB().cariData(judulKolom, SQL, JTableAnggota);
        }
        catch (Exception e) {
            System.out.print(e.toString());
        }
    }//GEN-LAST:event_txtCariKeyPressed

    private void JTableAnggotaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JTableAnggotaMouseClicked
        // TODO add your handling code here:
        try {
            int baris =JTableAnggota.getSelectedRow();
            txtID.setText(String.valueOf(JTableAnggota.getValueAt(baris,0)));
            txtNama.setText(String.valueOf(JTableAnggota.getValueAt(baris,1)));
            txtTempat.setText(String.valueOf(JTableAnggota.getValueAt(baris,2)));
            SimpleDateFormat dt  = new SimpleDateFormat("yyyy-MM-dd");
            txtTGL.setDate(dt.parse(String.valueOf(JTableAnggota.getValueAt(baris,3))));
            cmbJKL.setSelectedItem(String.valueOf(JTableAnggota.getValueAt(baris,4)));
            cmbStatus.setSelectedItem(String.valueOf(JTableAnggota.getValueAt(baris,5)));
            txtAlamat.setText(String.valueOf(JTableAnggota.getValueAt(baris,6)));
            txtTelp.setText(String.valueOf(JTableAnggota.getValueAt(baris,7))); 
            btnUbah.setEnabled(true);
            btnHapus.setEnabled(true);
            btnClear.setEnabled(true);
            txtNama.setEnabled(true);
            txtTempat.setEnabled(true);
            txtTGL.setEnabled(true);
            cmbJKL.setEnabled(true);
            cmbStatus.setEnabled(true);
            txtAlamat.setEnabled(true);
            txtTelp.setEnabled(true);
            btnSimpan.setEnabled(false);
        }
        catch (Exception e) {
            System.out.print(e.toString());
        }
    }//GEN-LAST:event_JTableAnggotaMouseClicked

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        // TODO add your handling code here:
        System.exit(0);
    }//GEN-LAST:event_btnKeluarActionPerformed

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCariActionPerformed

   
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new formAnggota().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable JTableAnggota;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cmbJKL;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtAlamat;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtNama;
    private com.toedter.calendar.JDateChooser txtTGL;
    private javax.swing.JTextField txtTelp;
    private javax.swing.JTextField txtTempat;
    // End of variables declaration//GEN-END:variables
}
