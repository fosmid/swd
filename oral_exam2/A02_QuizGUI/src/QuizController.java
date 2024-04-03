import javafx.fxml.FXML;
import javafx.scene.control.Label;
public class QuizController {
    @FXML
    private Label label;

    public void initialize() {
        String javaversion = System.getProperty("java.version");
        label.setText("Hello, JavaFX" + "\nRunning on Java ver " + javaversion);
    }
}
