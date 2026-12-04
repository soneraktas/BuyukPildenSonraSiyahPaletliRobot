package com.soner.labirentyarismasi03;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import static com.soner.labirentyarismasi03.Launcher.pi4j;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Robot_01");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }//end start

    @Override
    public void stop() throws Exception {
        // Kaynakları temizle ve kapat
        if (pi4j != null) {
            pi4j.shutdown();
            System.out.println("Pi4J sistemi güvenli bir şekilde kapatıldı.");
        }//end if
    }//end stop

}//end class
