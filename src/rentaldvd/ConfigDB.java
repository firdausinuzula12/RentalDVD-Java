package rentaldvd;
// mencari method untuk penomoran otomatis 
import java.sql.*;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.io.File;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;

public class ConfigDB {
    //variable ini digunakan pada method umum yang akan digunakan pada class ini saja.
    private String Password="";
    private String Username="root";
    private String Database="film";
    
    public Connection koneksi;
    
    public ConfigDB(){
        //untuk proses koneksi database mysql
    try {
        Class.forName("com.mysql.jdbc.Driver");
        koneksi=DriverManager.getConnection("jdbc:mysql://localhost:3306/"
            +this.Database,this.Username,this.Password);
        //System.out.println("Koneksi Berhasil");
    } catch (ClassNotFoundException | SQLException e) {
        JOptionPane.showMessageDialog(null,"""
        Maaf Terjadi Kesalahan pada Bagian : ["""+e.toString() +"]");
        }
    }
     
    public Object[][] isiTabel(String SQL, int jumlah) {
        Object[][] data=null;
        try{
            Statement st = ConfigDB.this.koneksi.createStatement();
            ResultSet rs = st.executeQuery(SQL);
            rs.last();
            int baris=rs.getRow();
            rs.beforeFirst();
            int j=0;
            data = new Object[baris][jumlah];
            while (rs.next()) {
                for(int i = 0; i < jumlah; i++){
                    data[j][i]=rs.getString(i+1);
                }j++;
            }       }
        catch(SQLException e){
            JOptionPane.showMessageDialog(null,"""
            Maaf Terjadi Kesalaha pada bagian method isiTable : 
            ["""+e.toString() +"]");
        }
    return data;
    }
    
    public void tampilTabel(String Judul[], String SQL, JTable Tabel){
        //untuk menampilkan judul tabel pada kolom dikomponen JTable dan juga sekaligus memanggil function isiTable yang suda dibuat,
        //gunanya untuk menampilkan data table pada setiap baris JTable.
        try {
            String title[]=Judul;
            int jum =title.length;
            Tabel.setModel(new DefaultTableModel(isiTabel(SQL,jum), title));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, """
            Maaf Terjadi Kesalahan pada bagian methode tampilTabel :
            ["""+e.toString() +"]");
        }
    }
    
    public void aturLebarKolom(JTable tabel, int baris[]) {
       //method ini digunakan untuk mengatur lebar dari setiap kolom judul pada komponen JTable.
        try{
            int getBaris[]=baris;
            int JumlahBaris=getBaris.length;
            tabel.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
            for (int i =0; i < JumlahBaris-1; i++) {
                tabel.getColumnModel().getColumn(i).setPreferredWidth(getBaris[i]);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, """
            Maaf Terjadi kesalahan pada bagian method aturLebarKolom : 
            {"""+e.toString() +"]");
        }
    }
    
    public void simpanData(String SQL) {
        //methode ini digunakan untuk proses simpan data untuk semua table.
        try {
            Statement st = ConfigDB.this.koneksi.createStatement();
            st.execute(SQL);
            st.close();
            JOptionPane.showMessageDialog(null, "Data berhasil disimpan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"""
            Maaf terjadi kesalahan pada bagian method simpanData : 
            ["""+e.toString() +"]");
        }
    }
    
    
    public void ubahData(String SQL) {
        //method ini digunakan unutk proses ubah data untuk semua table.
        try {
            Statement st = ConfigDB.this.koneksi.createStatement();
            st.execute(SQL);
            st.close();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, """ 
                Maaf terjadi kesalahan pada bagian methode ubahData : 
            ["""+e.toString() +"]");
        }
    }
    
    public void hapusData(String SQL){
        //method ini digunakan untuk proses hapus data untuk semua table.
        try{
            Statement st = ConfigDB.this.koneksi.createStatement();
            st.execute(SQL);
            st.close();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"""
            Maaf terjadi kesalahan pada bagian method hapusData : 
            ["""+e.toString() +"]");
        }
    }
    
    public boolean duplikasiData(String tabel, String Key, String nilai) {
        //function ini digunakan untuk proses pengecekan data yang sama sesuai dengan primary key yang digunakan.
        boolean ada =false;
        try {
            Statement st = ConfigDB.this.koneksi.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM "+tabel+" "
                    + "WHERE "+Key+"="+nilai);
            if (rs.next())
                {ada=true;}
            else
            {ada=false;}
        } catch (SQLException sqe) {
            /*JOptionPane.showMessageDialog(null, """
            Maaf Terhadi masalah pada bagian method duplikasiData :
            ["""+sqe.toString() +"]");*/
        }
        return ada;
    }
    
    public void cariData (String Judul[], String Cari, JTable Tabel) {
        //method ini digunakan untuk proses pencarian data dari berbagai table yang akan digunakan.
        try {
            Statement st = ConfigDB.this.koneksi.createStatement();
            String title[]=Judul;
            int jum =title.length;
            Tabel.setModel(new DefaultTableModel(isiTabel(Cari, jum), title));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"""
            Maaf terjadi kesalahan pada bagian method cariData : 
            ["""+e.toString() +"]");
        }
    }//2.12
    
    public void tampilLaporan(String laporanFile,String SQL) {
        //method ini digunakan untuk proses menampilkan beberapa laporan yang akan digunakan dengan query yang sudah disediakan.
        try{
            File file = new File(laporanFile);
            JasperDesign jasDes = JRXmlLoader.load(file);
            JRDesignQuery sqlQuery = new JRDesignQuery();
            sqlQuery.setText(SQL);
            jasDes.setQuery(sqlQuery);
            JasperReport JR = JasperCompileManager.compileReport(jasDes);
            JasperPrint JP = JasperFillManager.fillReport
                    (JR,null,ConfigDB.this.koneksi);
            JasperViewer.viewReport(JP);
        } catch (JRException e){
            JOptionPane.showMessageDialog(null, """
            Maaf Terjadi Kesalahan pada bagian method TampilLaporan :
            ["""+e.toString() +"]");   
        }
    }
    
    public int jumlahRecord (String SQL) {
        //digunakan untuk mengetahui jumlah record proses pencarian yang akan dilakukan dari masing-masing table yang akn dicari.
        int hasil=0;
        int i=0;
        try {
            Statement st=ConfigDB.this.koneksi.createStatement();
            ResultSet rs= st.executeQuery(SQL);
            while (rs.next()) {
                i++;    }
                hasil=i;
        }catch (Exception e) {
                    JOptionPane.showMessageDialog(null,"""
                   Maaf TerJadi Kesalahan pada bagian method jumlahRecord :
                    ["""+e.toString() +"]");
        }return hasil;
    }
    
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/film";
            String user = "root";
            String password = "";
            return DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver tidak ditemukan: " + e.getMessage());
        }
    }
}
