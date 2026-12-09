package com.soner.labirentyarismasi03;

import javafx.application.Application;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

import com.pi4j.Pi4J;
import com.pi4j.context.Context;
import com.pi4j.io.gpio.digital.DigitalOutput;
import com.pi4j.io.gpio.digital.DigitalState;

public class Launcher {
    static Context pi4j = null;
    static final String DB_URL = "jdbc:sqlite:/home/soner/LabirentVeritabani/yarismacilar.db";
/*
    //buraı pi3 için
    static DigitalOutput maviKablo=null;
    static DigitalOutput yesilKablo=null;
    static DigitalOutput sariKablo=null;
    static DigitalOutput turuncuKablo=null;
*/
    //buraı pi5 için
    static DigitalOutput morKablo=null;
    static DigitalOutput maviKablo=null;
    static DigitalOutput yesilKablo=null;

    static DigitalOutput turuncuKablo=null;
    static DigitalOutput kirmiziKablo=null;
    static DigitalOutput kahveKablo=null;

    public static void main(String[] args) {
        veritabaniOlustur();


        try {
            pi4j = Pi4J.newAutoContext();


            // Pini yapılandır ve oluştur
            var config1 = DigitalOutput.newConfigBuilder(pi4j)
                    .id("in1" + 26)
                    .name("mor" + 26)
                    .bcm(26)
                    .shutdown(DigitalState.LOW)// Uygulama kapanış güvenliği
                    .initial(DigitalState.LOW) // İlk açılış güvenliği
                    .build();

            morKablo = pi4j.create(config1);
            // ------------------------------------------------------------------------------------------


            // Pini yapılandır ve oluştur
            var config2 = DigitalOutput.newConfigBuilder(pi4j)
                    .id("in2" + 19)
                    .name("mavi" + 19)
                    .bcm(19)
                    .shutdown(DigitalState.LOW)// Uygulama kapanış güvenliği
                    .initial(DigitalState.LOW) // İlk açılış güvenliği
                    .build();

            maviKablo = pi4j.create(config2);
            // ------------------------------------------------------------------------------------------



            // Pini yapılandır ve oluştur
            var config3 = DigitalOutput.newConfigBuilder(pi4j)
                    .id("in3" + 13)
                    .name("yesil" + 13)
                    .bcm(13)
                    .shutdown(DigitalState.LOW)// Uygulama kapanış güvenliği
                    .initial(DigitalState.LOW) // İlk açılış güvenliği
                    .build();

            yesilKablo = pi4j.create(config3);
            // ------------------------------------------------------------------------------------------



            // Pini yapılandır ve oluştur
            var config4 = DigitalOutput.newConfigBuilder(pi4j)
                    .id("in4" + 22)
                    .name("turuncu" + 22)
                    .bcm(22)
                    .shutdown(DigitalState.LOW)// Uygulama kapanış güvenliği
                    .initial(DigitalState.LOW) // İlk açılış güvenliği
                    .build();

            turuncuKablo = pi4j.create(config4);
            // ------------------------------------------------------------------------------------------



            // Pini yapılandır ve oluştur
            var config5 = DigitalOutput.newConfigBuilder(pi4j)
                    .id("in5" + 27)
                    .name("kirmizi" + 27)
                    .bcm(27)
                    .shutdown(DigitalState.LOW)// Uygulama kapanış güvenliği
                    .initial(DigitalState.LOW) // İlk açılış güvenliği
                    .build();

            kirmiziKablo = pi4j.create(config5);
            // ------------------------------------------------------------------------------------------



            // Pini yapılandır ve oluştur
            var config6 = DigitalOutput.newConfigBuilder(pi4j)
                    .id("in6" + 17)
                    .name("kahve" + 17)
                    .bcm(17)
                    .shutdown(DigitalState.LOW)// Uygulama kapanış güvenliği
                    .initial(DigitalState.LOW) // İlk açılış güvenliği
                    .build();

            kahveKablo = pi4j.create(config6);
            // ------------------------------------------------------------------------------------------


        }catch (Exception e){
            System.err.println("Bir hata oluştu: " + e.getMessage());
            e.printStackTrace();
        }//end catch


        // ...............................................................................
        Application.launch(HelloApplication.class, args);
    }//end main

    static void veritabaniOlustur() {
        String sql = """
                CREATE TABLE IF NOT EXISTS yarismacilar (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    ad TEXT NOT NULL,
                    sinif TEXT NOT NULL,
                    sure REAL NOT NULL
                )
                """;

        try {
            Class.forName("org.sqlite.JDBC");

            //Bu yapı, işlem tamamlandığında bağlantıyı ve sorgu nesnesini otomatik kapatır.
            try (Connection conn = DriverManager.getConnection(DB_URL);
                 Statement stmt = conn.createStatement())
            {
                stmt.execute(sql);
                System.out.println("Veritabanı hazır.");
            }

        } catch (Exception e) {
            System.out.println("Veritabanı oluşturulamadı!");
            e.printStackTrace();
        }//end catch

    }//end veritabaniOlustur

}//end class