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

import static com.soner.labirentyarismasi03.Launcher.morKablo;
import static com.soner.labirentyarismasi03.Launcher.maviKablo;
import static com.soner.labirentyarismasi03.Launcher.yesilKablo;

import static com.soner.labirentyarismasi03.Launcher.turuncuKablo;
import static com.soner.labirentyarismasi03.Launcher.kirmiziKablo;
import static com.soner.labirentyarismasi03.Launcher.kahveKablo;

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


    public void initialize(){
        morKablo.low();//bcm 26
        maviKablo.low();//bcm 19
        yesilKablo.low();//bcm 13

        turuncuKablo.low();//bcm 22
        kirmiziKablo.low();//bcm 27
        kahveKablo.low();//bcm 17
    }//end initialize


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

        //ROBOT DURUYOR
        morKablo.low();//bcm 26
        maviKablo.low();//bcm 19
        yesilKablo.low();//bcm 13

        turuncuKablo.low();//bcm 22
        kirmiziKablo.low();//bcm 27
        kahveKablo.low();//bcm 17
    }//end klavyeden_tus_serbest_birakildi



    @FXML
    void klavyeden_tusa_basildi(KeyEvent event) {
        System.out.println("klavyeden_tusa_basildi metodu çalıştı");


        if (event.getCode() == KeyCode.A){
            System.out.println("A tuşuna bastınız ...");

            //ROBOT SOLA GİDİYOR
            morKablo.low();//bcm 26
            maviKablo.low();//bcm 19
            yesilKablo.low();//bcm 13

            turuncuKablo.low();//bcm 22
            kirmiziKablo.high();//bcm 27
            kahveKablo.low();//bcm 17
        }else if (event.getCode() == KeyCode.S){
            System.out.println("S tuşuna bastınız ...");

            //ROBOT GERİ GİDİYOR
            morKablo.low();//bcm 26
            maviKablo.high();//bcm 19
            yesilKablo.low();//bcm 13

            turuncuKablo.low();//bcm 22
            kirmiziKablo.low();//bcm 27
            kahveKablo.low();//bcm 17
        }else if (event.getCode() == KeyCode.D){
            System.out.println("D tuşuna bastınız ...");

            //ROBOT SAĞA GİDİYOR
            morKablo.low();//bcm 26
            maviKablo.low();//bcm 19
            yesilKablo.low();//bcm 13

            turuncuKablo.high();//bcm 22
            kirmiziKablo.low();//bcm 27
            kahveKablo.low();//bcm 17
        }else if (event.getCode() == KeyCode.W){
            System.out.println("W tuşuna bastınız ...");

            // ROBOT İLERİ GİDİYOR
            morKablo.high();//bcm 26
            maviKablo.low();//bcm 19
            yesilKablo.low();//bcm 13

            turuncuKablo.low();//bcm 22
            kirmiziKablo.low();//bcm 27
            kahveKablo.low();//bcm 17
        } else if (event.getCode() == KeyCode.O) {
            System.out.println("O tuşuna bastınız ...");

            // ROBOT SOLA YENGEÇ HAREKETİ YAPIYOR
            morKablo.low();//bcm 26
            maviKablo.low();//bcm 19
            yesilKablo.high();//bcm 13

            turuncuKablo.low();//bcm 22
            kirmiziKablo.low();//bcm 27
            kahveKablo.low();//bcm 17
        } else if (event.getCode() == KeyCode.P) {
            System.out.println("P tuşuna bastınız ...");

            // ROBOT SAĞA YENGEÇ HAREKETİ YAPIYOR
            morKablo.low();//bcm 26
            maviKablo.low();//bcm 19
            yesilKablo.low();//bcm 13

            turuncuKablo.low();//bcm 22
            kirmiziKablo.low();//bcm 27
            kahveKablo.high();//bcm 17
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