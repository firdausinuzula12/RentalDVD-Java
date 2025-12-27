package rentaldvd;
import javax.swing.JOptionPane; // membuat pesan dialog
import java.sql.*; // untuk menampilkan data dari perintah query
import rentaldvd.ConfigDB; 

public class formFilem extends javax.swing.JFrame {
 //method yang digunakan untuk mendeklarasikan judul kolom.
    String judulKolom[]={"Kode Film","Judul","Genre","Tahun","Asal","Stok"};
    String sqlFilm="SELECT*FROM film"; 
    int lebarKolom[]={100,300,100,60,200,60};

    private void kondisiAwal() {
        btnSimpan.setText("Tambah");
        //Aktif hanya tombol Tambah & Keluar
        btnSimpan.setEnabled(true);
        btnKeluar.setEnabled(true);
        
        //Tombol lain mati 
        btnUbah.setEnabled(false);
        btnHapus.setEnabled(false);
        btnClear.setEnabled(false);
        
        //Nonaktifkan field input
        txtKode.setEnabled(false);
        txtJudul.setEnabled(false);
        txtAsal.setEnabled(false);
        txtStok.setEnabled(false);
        txtTahun.setEnabled(false);
        cmbGenre.setEnabled(false);
    }
    
    public formFilem() {
    initComponents();
        txtKode.setText(generateKodeFilm());
    // untuk memposisikan form ditengah layar.
        this.setLocationRelativeTo(null);
        new ConfigDB().tampilTabel(judulKolom, sqlFilm, JTableFilm);    
        new ConfigDB().aturLebarKolom(JTableFilm, lebarKolom);
    }       
    
    public String generateKodeFilm() {
        String kode = "F001";
        try{
            Statement st = (Statement) new ConfigDB().koneksi.createStatement();
            ResultSet rs = st.executeQuery("SELECT MAX(KodeFilm) FROM film");
            if (rs.next()) {
                String lastKode = rs.getString(1);
                if(lastKode != null) {
                    //Ambil angka setelah huruf F
                    int nomor = Integer.parseInt(lastKode.substring(1));
                    nomor++;
                    kode = String.format("F%03d", nomor); // hasil: A-002, A-003
                }
            }
        } catch (Exception e) {
            System.out.println("Error generate kode: "+ e.toString());
        }
        return kode;
    }
    
    private void clearForm() {
        txtKode.setText(null);
        txtJudul.setText(null);
        txtAsal.setText(null);
        txtStok.setText(null);
        txtTahun.setText(null);
        txtKode.requestFocus();
        cmbGenre.setSelectedIndex(0);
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
        txtStok = new javax.swing.JTextField();
        txtAsal = new javax.swing.JTextField();
        txtTahun = new javax.swing.JTextField();
        txtJudul = new javax.swing.JTextField();
        txtKode = new javax.swing.JTextField();
        cmbGenre = new javax.swing.JComboBox<>();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        JTableFilm = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnRefresh = new javax.swing.JButton();
        btnKeluar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Kode film");

        jLabel2.setText("Judul");

        jLabel3.setText("Genre");

        jLabel4.setText("Tahun");

        jLabel5.setText("Asal Negara");

        jLabel6.setText("Stok");

        txtJudul.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtJudulActionPerformed(evt);
            }
        });

        cmbGenre.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Action", "Education", "Adventure", "Animation", "Comedy", "Ramantic", "Documentary", "Family", "Fantasy", "History", "Horror" }));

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

        btnHapus.setText("Hapus");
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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1)
                    .addComponent(jLabel6))
                .addGap(83, 83, 83)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtKode)
                    .addComponent(txtJudul)
                    .addComponent(txtTahun)
                    .addComponent(txtAsal)
                    .addComponent(txtStok)
                    .addComponent(cmbGenre, 0, 232, Short.MAX_VALUE))
                .addGap(43, 43, 43)
                .addComponent(btnSimpan)
                .addGap(32, 32, 32)
                .addComponent(btnUbah)
                .addGap(18, 18, 18)
                .addComponent(btnHapus)
                .addGap(18, 18, 18)
                .addComponent(btnClear)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1)
                    .addComponent(txtKode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtJudul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(9, 9, 9)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cmbGenre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel4)
                    .addComponent(txtTahun, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel5)
                    .addComponent(txtAsal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSimpan)
                            .addComponent(btnUbah)
                            .addComponent(btnHapus)
                            .addComponent(btnClear)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtStok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))))
                .addGap(14, 14, Short.MAX_VALUE))
        );

        JTableFilm.setModel(new javax.swing.table.DefaultTableModel(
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
        JTableFilm.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JTableFilmMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(JTableFilm);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 823, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(125, 125, 125))
        );

        jLabel7.setText("Pencarian Judul Film");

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

        btnKeluar.setText("Keluar");
        btnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeluarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addGap(43, 43, 43)
                .addComponent(txtCari)
                .addGap(28, 28, 28)
                .addComponent(btnRefresh)
                .addGap(55, 55, 55)
                .addComponent(btnKeluar)
                .addGap(343, 343, 343))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRefresh)
                    .addComponent(btnKeluar))
                .addContainerGap(38, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 327, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtJudulActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtJudulActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtJudulActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
    if(btnSimpan.getText().equals("Tambah")) {
        //ubah tombol jadi simpan
        btnSimpan.setText("Simpan");
        
        //Aktifkan field input
        txtJudul.setEnabled(true);
        txtAsal.setEnabled(true);
        txtStok.setEnabled(true);
        txtTahun.setEnabled(true);
        cmbGenre.setEnabled(true);
        
        //Auto generate Kode film
        txtKode.setText(generateKodeFilm());
        txtKode.setEnabled(false); //kode otomatis, tidak bisa di edit
        txtJudul.requestFocus();
    } else{
        
        //Simpan data kode 
    try { if (txtKode.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Kode fim belum diisi");
            txtKode.requestFocus();
        } else if (txtJudul.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Judul film belum diisi");
            txtJudul.requestFocus();
        } else if (String.valueOf(cmbGenre.getSelectedItem())
            ==".:Pilih Judul :."){
            JOptionPane.showMessageDialog(null, "Genre film belum diisi");
            cmbGenre.requestFocus();
        } else if(txtTahun.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Genre  film belum diisi");
            txtTahun.requestFocus();
        } else if (txtAsal.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Asal negara film belum diisi");
            txtAsal.requestFocus();
        } else if (txtStok.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Stok film belum diisi");
            txtStok.requestFocus();
        }else if(new ConfigDB().duplikasiData("film", "KodeFilm",
                txtKode.getText())==true){
            JOptionPane.showMessageDialog(null, "Kode film sudah terdaftar");
            Statement st = (Statement) new ConfigDB().koneksi.createStatement();
            var rs = st.executeQuery("SELECT * FROM film WHERE KodeFilm=" 
                + "'"+txtKode.getText()+"'");
            if(rs.next()) {
                txtJudul.setText(rs.getString("judul"));
                cmbGenre.setSelectedItem(String.valueOf(rs.getString("genre")));
                txtTahun.setText(rs.getString("tahun"));
                txtAsal.setText(rs.getString("asal"));
                txtStok.setText(rs.getString("stok"));
            }
        }else{
            String SQL="INSERT INTO film VALUES ('"
                    +txtKode.getText()+"'," 
                    +"'"+txtJudul.getText()+"','"
                    +String.valueOf(cmbGenre.getSelectedItem()) +"','"
                    +txtTahun.getText()+"','"
                    +txtAsal.getText()+"','"
                    +txtStok.getText()+"')";
            new ConfigDB().simpanData(SQL);
            new ConfigDB().tampilTabel(judulKolom, sqlFilm,JTableFilm);
            new ConfigDB().aturLebarKolom(JTableFilm, lebarKolom);
            
            //reset form
            clearForm();
            kondisiAwal(); //balik ke kondisi awal
        }
        }catch (Exception e) {
            System.out.println(e.toString());
        }  
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        try {
            if ((txtKode.getText().isEmpty())&&
                (txtJudul.getText().isEmpty())&&
                (txtAsal.getText().isEmpty())&&
                (txtTahun.getText().isEmpty())&&
                (txtStok.getText().isEmpty())&&
                (String.valueOf(cmbGenre.getSelectedItem())==
                    ".: Pilih Judul :."))
            {
                JOptionPane.showMessageDialog(null, "Silahkan Pilih Data dulu untuk proses Ubah");
                JTableFilm.requestFocus();
        }else{
              String SQL="UPDATE film SET Judul=" 
                      +"'"+txtJudul.getText()+"',"
                      +"genre='"+String.valueOf(cmbGenre.getSelectedItem())+"',"
                      +"tahun='"+txtTahun.getText()+"',"
                      +"asal='"+txtAsal.getText()+"',"
                      +"stok='"+txtStok.getText()+"' "
                      +"WHERE KodeFilm='"+txtKode.getText()+"'";
              new ConfigDB().ubahData(SQL);
              new ConfigDB().tampilTabel(judulKolom, sqlFilm, JTableFilm);
              new ConfigDB().aturLebarKolom(JTableFilm, lebarKolom);
              
              //reset form
            clearForm();
            kondisiAwal(); //balik ke kondisi awal
            }
        } catch (Exception e) {
            System.out.print(e.toString());
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // TODO add your handling code here:
        try{
            if((txtKode.getText().isEmpty())
                &&(txtJudul.getText().isEmpty())
                &&(txtAsal.getText().isEmpty())
                &&(txtTahun.getText().isEmpty())
                &&(txtStok.getText().isEmpty())
                &&(String.valueOf(cmbGenre.getSelectedItem())
                    ==".:Pilih Judul :."))
            {JOptionPane.showMessageDialog(null,"Silahkan Pilih Data dulu untuk proses Hapus");
                JTableFilm.requestFocus();
            } else {
                String SQL="DELETE FROM film WHERE KodeFilm="
                        +"'"+txtKode.getText()+"'"; 
                new ConfigDB().hapusData(SQL);
                new ConfigDB().tampilTabel(judulKolom, sqlFilm, JTableFilm);
                new ConfigDB().aturLebarKolom(JTableFilm, lebarKolom);
                
            //reset form
            clearForm();
            kondisiAwal(); //balik ke kondisi awal
            }
        } catch (Exception e)
        {System.out.print(e.toString());}
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        // TODO add your handling code here:
        // untuk menghapus inputan data dari table.
        txtKode.setText(null);
        txtJudul.setText(null);
        txtAsal.setText(null);
        txtStok.setText(null);
        txtTahun.setText(null);
        cmbGenre.setSelectedItem(String.valueOf(".:Pilih Judul :."));
        
        //reset form
            clearForm();
            kondisiAwal(); //balik ke kondisi awal
        
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        // TODO add your handling code here:
        new ConfigDB().tampilTabel(judulKolom, sqlFilm, JTableFilm);
        new ConfigDB().aturLebarKolom(JTableFilm, lebarKolom);
        txtCari.setText("");
        
        //reset form
            clearForm();
            kondisiAwal(); //balik ke kondisi awal
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void JTableFilmMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JTableFilmMouseClicked
        // TODO add your handling code here:
        // digunakan untuk menampilkan data perbaris dan ditampilkan dimasing-masing inputan data yang tersedia.
        try{
            int baris = JTableFilm.getSelectedRow();
            txtKode.setText(String.valueOf(JTableFilm.getValueAt(baris,0)));
            txtJudul.setText(String.valueOf(JTableFilm.getValueAt(baris,1)));
            cmbGenre.setSelectedItem(String.valueOf(JTableFilm.getValueAt(baris,2)));
            txtTahun.setText(String.valueOf(JTableFilm.getValueAt(baris,3)));
            txtAsal.setText(String.valueOf(JTableFilm.getValueAt(baris,4)));
            txtStok.setText(String.valueOf(JTableFilm.getValueAt(baris,5)));
            btnUbah.setEnabled(true);
            btnHapus.setEnabled(true);
            btnClear.setEnabled(true);
            txtJudul.setEnabled(true);
            cmbGenre.setEnabled(true);
            txtTahun.setEnabled(true);
            txtAsal.setEnabled(true);
            txtStok.setEnabled(true);
            btnSimpan.setEnabled(false);
        } catch (Exception e) {
            System.out.print(e.toString());
        }
    }//GEN-LAST:event_JTableFilmMouseClicked

    private void txtCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCariKeyPressed
        // TODO add your handling code here:
        try{
            String SQL="SELECT*FROM film WHERE Judul like" 
                    + "'%"+txtCari.getText()+"%'";
            new ConfigDB().cariData(judulKolom, SQL, JTableFilm);
        } catch (Exception e) {
            System.out.print(e.toString());
        }
    }//GEN-LAST:event_txtCariKeyPressed

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        // TODO add your handling code here:
        System.exit(0);
    }//GEN-LAST:event_btnKeluarActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new formFilem().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable JTableFilm;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cmbGenre;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField txtAsal;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtJudul;
    private javax.swing.JTextField txtKode;
    private javax.swing.JTextField txtStok;
    private javax.swing.JTextField txtTahun;
    // End of variables declaration//GEN-END:variables
}
