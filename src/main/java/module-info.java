module cz.fucelasps.kontrolaautobaterie {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.fucelasps.kontrolaautobaterie to javafx.fxml;
    exports cz.fucelasps.kontrolaautobaterie;
}