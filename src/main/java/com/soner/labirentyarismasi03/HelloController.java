package com.soner.labirentyarismasi03;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class HelloController {
    String isim="?";
    String sinif="?";

    long baslangicZamani;
    long bitisZamani;

    double saniyeCinsindenYarisSuresi;

    @FXML
    private Label bildirimAlani;

    @FXML
    private TextField yarismaciIsmiGirisAlani;

    @FXML
    private TextField yarismaciSinifiGirisAlani;

    @FXML
    void yarisiBaslatButonuYonet(ActionEvent event) {
        System.out.println("yarisi Baslat Butonu tıklandı");
        bildirimAlani.setText(yarismaciSinifiGirisAlani.getText()+" ---> "+yarismaciIsmiGirisAlani.getText()+" yarışıyor");
        this.isim=yarismaciIsmiGirisAlani.getText();
        System.out.println("yarışmacı...:"+this.isim);
        this.sinif=yarismaciSinifiGirisAlani.getText();
        System.out.println("sınıfı...:"+this.sinif);

        baslangicZamani = System.nanoTime();
    }//end yarisiBaslatButonuYonet

    @FXML
    void yarisiBitirButonuYonet(ActionEvent event) {
        System.out.println("yarisi Bitir Butonu tıklandı");

        bitisZamani = System.nanoTime();
        long gecenSure = bitisZamani - baslangicZamani;
        this.saniyeCinsindenYarisSuresi = gecenSure / 1_000_000_000.0;
        System.out.println("Yarış süresi...: " + this.saniyeCinsindenYarisSuresi + " saniye");

        bildirimAlani.setText(String.format("%.3f saniye", this.saniyeCinsindenYarisSuresi));

        yarismaciKaydet();
    }//end yarisiBitirButonuYonet

    void yarismaciKaydet() {
        String sql = """
            INSERT INTO yarismacilar (ad, sinif, sure)
            VALUES (?, ?, ?)
            """;

        try (Connection conn = DriverManager.getConnection(Launcher.DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, isim);
            pstmt.setString(2, sinif);
            pstmt.setDouble(3, saniyeCinsindenYarisSuresi);

            pstmt.executeUpdate();

            System.out.println("Yarışmacı başarıyla kaydedildi.");
        }catch (SQLException e) {
            System.out.println("Yarışmacı kaydedilemedi!");
            e.printStackTrace();
        }//end catch
    }//end yarismaciKaydet

    //------------------------------------------------------------------------------------------------------------------


    @FXML
    void klavyeden_tus_serbest_birakildi(KeyEvent event) {
        System.out.println("klavyeden_tus_serbest_birakildi fonksiyonu");
        //ileriGeri.dur();
    }//end klavyeden_tus_serbest_birakildi



    @FXML
    void klavyeden_tusa_basildi(KeyEvent event) {
        System.out.println("klavyeden_tusa_basildi metodu çalıştı");


        if (event.getCode() == KeyCode.A){
            System.out.println("A tuşuna bastınız ...");
            //ileriGeri.solaHareketYap();
        }else if (event.getCode() == KeyCode.S){
            System.out.println("S tuşuna bastınız ...");
            //ileriGeri.geriHareketYap();
        }else if (event.getCode() == KeyCode.D){
            System.out.println("D tuşuna bastınız ...");
            //ileriGeri.sagaHareketYap();
        }else if (event.getCode() == KeyCode.W){
            System.out.println("W tuşuna bastınız ...");
            //ileriGeri.ileriHareketYap();
        }//end else

//YÖN TUŞLARINI LAPTAP DA KULLANABİLDİK AMA RASPBERY DE KULLANAMADIK
/*

        if (event.getCode() == KeyCode.UP){
            System.out.println("yukarı yön tuşuna bastınız ...");
            Main.ileriGeri.ileriHareketYap();
        }else if (event.getCode() == KeyCode.DOWN){
            System.out.println("aşağı yön tuşuna bastınız ...");
            Main.ileriGeri.geriHareketYap();
        }else if (event.getCode() == KeyCode.RIGHT){
            System.out.println("sağ yön tuşuna bastınız ...");
            Main.ileriGeri.sagaHareketYap();
        }else if (event.getCode() == KeyCode.LEFT){
            System.out.println("sol yön tuşuna bastınız ...");
            Main.ileriGeri.solaHareketYap();
        }//end else
*/


    }//end klavyeden_tusa_basildi metodu


}//end class