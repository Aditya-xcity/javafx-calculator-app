// Write a JavaFX program to create a basic calculator

/*
Name - ADITYA BHARDWAJ
Section - D2
Roll No - 07
Course – B TECH
Branch – CSE
*/

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class JavaFxCalculator extends Application {

    private TextField display = new TextField();
    private double num1 = 0;
    private String operator = "";

    @Override
    public void start(Stage primaryStage) {
        display.setEditable(false);
        display.setPrefHeight(50);

        GridPane grid = new GridPane();

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+"
        };

        int row = 1;
        int col = 0;

        for (String text : buttons) {
            Button btn = new Button(text);
            btn.setPrefSize(60, 60);

            btn.setOnAction(e -> handleButton(text));

            grid.add(btn, col, row);

            col++;
            if (col > 3) {
                col = 0;
                row++;
            }
        }

        grid.add(display, 0, 0, 4, 1);

        Scene scene = new Scene(grid, 250, 300);
        primaryStage.setTitle("Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void handleButton(String value) {
        if (value.matches("[0-9]")) {
            display.setText(display.getText() + value);
        } else if (value.matches("[+\\-*/]")) {
            num1 = Double.parseDouble(display.getText());
            operator = value;
            display.clear();
        } else if (value.equals("=")) {
            double num2 = Double.parseDouble(display.getText());
            double result = 0;

            switch (operator) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    result = num2 != 0 ? num1 / num2 : 0;
                    break;
            }

            display.setText(String.valueOf(result));
        } else if (value.equals("C")) {
            display.clear();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}