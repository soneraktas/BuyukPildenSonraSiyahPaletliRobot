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

    static DigitalOutput maviKablo=null;
    static DigitalOutput yesilKablo=null;
    static DigitalOutput sariKablo=null;
    static DigitalOutput turuncuKablo=null;

    public static void main(String[] args) {
        veritabaniOlustur();


        try {
            pi4j = Pi4J.newAutoContext();


            // Pini yapılandır ve oluştur
            var config1 = DigitalOutput.newConfigBuilder(pi4j)
                    .id("in1" + 17)
                    .name("turuncu" + 17)
                    .bcm(17)
                    .shutdown(DigitalState.LOW)// Uygulama kapanış güvenliği
                    .initial(DigitalState.LOW) // İlk açılış güvenliği
                    .build();

            turuncuKablo = pi4j.create(config1);
            // ------------------------------------------------------------------------------------------


            // Pini yapılandır ve oluştur
            var config2 = DigitalOutput.newConfigBuilder(pi4j)
                    .id("in2" + 27)
                    .name("sari" + 27)
                    .bcm(27)
                    .shutdown(DigitalState.LOW)// Uygulama kapanış güvenliği
                    .initial(DigitalState.LOW) // İlk açılış güvenliği
                    .build();

            sariKablo = pi4j.create(config2);
            // ------------------------------------------------------------------------------------------



            // Pini yapılandır ve oluştur
            var config3 = DigitalOutput.newConfigBuilder(pi4j)
                    .id("in3" + 6)
                    .name("yesil" + 6)
                    .bcm(6)
                    .shutdown(DigitalState.LOW)// Uygulama kapanış güvenliği
                    .initial(DigitalState.LOW) // İlk açılış güvenliği
                    .build();

            yesilKablo = pi4j.create(config3);
            // ------------------------------------------------------------------------------------------



            // Pini yapılandır ve oluştur
            var config4 = DigitalOutput.newConfigBuilder(pi4j)
                    .id("in4" + 5)
                    .name("LED Pin " + 5)
                    .bcm(5)
                    .shutdown(DigitalState.LOW)// Uygulama kapanış güvenliği
                    .initial(DigitalState.LOW) // İlk açılış güvenliği
                    .build();

            maviKablo = pi4j.create(config4);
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