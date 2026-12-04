module com.soner.labirentyarismasi03 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.graphics;
    requires com.pi4j;


    opens com.soner.labirentyarismasi03 to javafx.fxml;
    exports com.soner.labirentyarismasi03;
}