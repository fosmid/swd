/**
 * Main driver class for implementing QuizController class, which creates a UI for a simple
 * quiz about geology and global tectonics, intended for a young middle school learner.
 *
 * @author KJ Foster-Middleton
 */
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws Exception{
        Parent root = FXMLLoader.load(getClass().getResource("quiz.fxml"));
        stage.setTitle("Quiz 1");
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}