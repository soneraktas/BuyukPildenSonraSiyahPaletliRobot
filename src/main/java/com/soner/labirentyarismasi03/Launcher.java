package com.soner.labirentyarismasi03;

import javafx.application.Application;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Launcher {
    //static final String DB_URL = "jdbc:sqlite:yarismacilar.db";
    static final String DB_URL = "jdbc:sqlite:/home/soner/LabirentVeritabani/yarismacilar.db";

    public static void main(String[] args) {
        veritabaniOlustur();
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