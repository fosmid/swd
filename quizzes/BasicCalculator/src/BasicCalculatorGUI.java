import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Objects;

import static java.lang.Integer.parseInt;

public class BasicCalculatorGUI {
    @FXML
    private TextField numberScreen;

    private double num1;
    private double num2;
    private double result;
    private String operation;
    private static final DecimalFormat decimal = new DecimalFormat();

    @FXML
    void initialize(){
        decimal.setRoundingMode(RoundingMode.CEILING);
    }

    @FXML
    void getResult(ActionEvent event) {
        if (Objects.equals(operation,null)){
            result = num1;
        }
        else {
            switch (operation) {
                case "+":
                    result = num1 + num2;
                    break;
                case "−":
                    result = num1 - num2;
                    break;
                case "÷":
                    result = num1 / num2;
                    break;
                case "×":
                    result = num1 * num2;
                    break;
                default:
                    result = num1;
            }
        }
        num1 = result;
        numberScreen.setText(decimal.format(result));
    }

    @FXML
    void inputNumber(ActionEvent event) {
        Button button = (Button) event.getSource();
        String display = numberScreen.getText() + button.getText();
        numberScreen.setText(display);
        if (Objects.equals(operation, null)){
            num1=parseInt(display);
        }
        else{
            num2=parseInt(display);
        }
    }
    @FXML
    void selectOperator(ActionEvent event){
        numberScreen.clear();
        Button button = (Button) event.getSource();
        operation = button.getText();

    }
    @FXML
    void clearAll(ActionEvent event){
        numberScreen.clear();
        operation = "";
        num1 = 0;
        num2 = 0;
        result = 0;
    }

}
