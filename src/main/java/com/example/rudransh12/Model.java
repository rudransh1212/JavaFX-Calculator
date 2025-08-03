package com.example.rudransh12;// Make sure this matches your project's package name

public class Model {
    public double calculate(double number1, double number2, String operator) {
        switch (operator) {
            case "+":
                return number1 + number2;
            case "-":
                return number1 - number2;
            case "*":
                return number1 * number2;
            case "/":
                if (number2 == 0) {
                    return 0; // Or handle division by zero error
                }
                return number1 / number2;
            default:
                return 0;
        }
    }
}
