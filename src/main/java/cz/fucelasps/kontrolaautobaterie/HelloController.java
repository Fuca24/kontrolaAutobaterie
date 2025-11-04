package cz.fucelasps.kontrolaautobaterie;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private Label lblVnitrniOdpor;

    @FXML
    private TextField napeti1;

    @FXML
    private TextField napeti2;

    @FXML
    private TextField proud1;

    @FXML
    private TextField proud2;

    @FXML
    void onBTNvilpocti(ActionEvent event) {
        lblVnitrniOdpor.setText("zatím nic \r\n ale Ohmov zakon zni U=I*R");

    }

}
