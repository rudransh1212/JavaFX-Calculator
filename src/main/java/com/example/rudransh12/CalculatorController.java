package com.example.rudransh12; // Make sure this matches your project's package name

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class CalculatorController {

    @FXML
    private TextField display;

    private String operator = "";
    private double number1 = 0;
    private boolean start = true;
    private final Model model = new Model();

    @FXML
    private void processNumber(ActionEvent event) {
        if (start) {
            display.setText("");
            start = false;
        }
        String value = ((Button)event.getSource()).getText();
        display.setText(display.getText() + value);
    }

    @FXML
    private void processOperator(ActionEvent event) {
        String value = ((Button)event.getSource()).getText();

        if (!value.equals("=")) {
            if (!operator.isEmpty()) {
                return;
            }
            operator = value;
            number1 = Double.parseDouble(display.getText());
            display.setText("");
        }
    }

    @FXML
    private void processEquals(ActionEvent event) {
        if (operator.isEmpty()) {
            return;
        }
        double number2 = Double.parseDouble(display.getText());
        double result = model.calculate(number1, number2, operator);
        display.setText(String.valueOf(result));
        operator = "";
        start = true;
    }

    @FXML
    private void processClear(ActionEvent event) {
        display.setText("0");
        operator = "";
        start = true;
    }
}
