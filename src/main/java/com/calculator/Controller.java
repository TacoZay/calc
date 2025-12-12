package com.calculator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class Controller {
    
    @FXML
    private TextField display;

    private long number1 = 0;
    private String operator = "";
    private boolean start = true;

    @FXML
    public void processNumpad(ActionEvent event){
        if(start){
            display.setText("");
            start = false;
        }

        String value = ((Button)event.getSource()).getText();
        display.setText(display.getText() + value);
    }

    @FXML 
    public void processOperator(ActionEvent event){
        String value = ((Button)event.getSource()).getText();

        if(!value.equals("=") && !value.equals("C")){
            
            //handles the operators
            if(!operator.isEmpty()) return;

            operator = value;
            number1 = Long.parseLong(display.getText());
            display.setText("");
        } else if(value.equals("C")) {
            //Handle clear
            operator = "";
            number1 = 0;
            display.setText("");
            start = true;
        } else {
            //Handle Equals (=)
            if (operator.isEmpty()) return;

            long number2 = Long.parseLong(display.getText());

            //Uses the existing calculate method
            float output = calculate(number1, number2, operator);
            display.setText(String.valueOf(output));
            operator = "";
            start = true;
        }
    }

    private float calculate(long num1, long num2, String op){
        switch(op){
            case "+": return num1 + num2;
            case "-": return num1 - num2;
            case "*": return num1 * num2;
            case "/":
                if (num2 == 0) return 0;
                return (float) num1 / num2;
            default: return  0;
            
        }
    }
}
