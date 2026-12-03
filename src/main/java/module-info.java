module org.example.vetluna {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.vetluna to javafx.fxml;
    exports org.example.vetluna;
}