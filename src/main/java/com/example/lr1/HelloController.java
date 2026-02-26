package com.example.lr1;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField gldField;

    @FXML
    private TextField btcField;

    @FXML
    private TextField usdField;

    @FXML
    private Label resultLabel;

    @FXML
    private CheckBox reverseBox;

    private final Converter converter = new Converter();

    @FXML
    private void convertGLD() {
        convert(gldField.getText(), "GLD_SLV");
    }

    @FXML
    private void convertBTC() {
        convert(btcField.getText(), "BTC_ETH");
    }

    @FXML
    private void convertUSD() {
        convert(usdField.getText(), "USD_RUB");
    }

    private void convert(String text, String type) {
        try {
            double value = Double.parseDouble(text);
            double result = converter.convert(value, type, reverseBox.isSelected());
            resultLabel.setText(String.valueOf(result));
        } catch (Exception e) {
            resultLabel.setText("Ошибка ввода");
        }
    }
}