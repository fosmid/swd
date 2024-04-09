import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import javax.swing.text.html.ImageView;

public class QuizController {

    @FXML
    private Button continueButton;

    @FXML
    private ImageView earthImg;

    @FXML
    private ToggleGroup q1AnswerGroup;

    @FXML
    private Button q1NextButton;

    @FXML
    private Button q1prevButton;

    @FXML
    private Tab q1tab;

    @FXML
    private Button q2NextButton;

    @FXML
    private CheckBox q2ans1;

    @FXML
    private CheckBox q2ans2;

    @FXML
    private CheckBox q2ans3;

    @FXML
    private CheckBox q2ans4;

    @FXML
    private Button q2nextButton;

    @FXML
    private Button q2prevButton;

    @FXML
    private Tab q2tab;

    // Weekdays
    ObservableList<String> q3answers = FXCollections.observableArrayList("Hawaii", "tectonic", "magma", "Pacific");

    @FXML
    private ComboBox<String> q3box1;

    @FXML
    private ComboBox<String> q3box2;

    @FXML
    private ComboBox<String> q3box3;

    @FXML
    private ComboBox<String> q3box4;

    //private final ArrayList question3 = new String[]{"","Hawaii", "magma", "tectonic", ""};

    @FXML
    private Button q3nextButton;

    @FXML
    private Button q3prevButton;

    @FXML
    private Tab q3tab;

    @FXML
    private ToggleGroup q4AnswerGroup;

    @FXML
    private Button q4prevButton;

    @FXML
    private Tab q4tab;

    @FXML
    private TreeView<?> q5answerTree;


    @FXML
    private Button q5prevButton;

    @FXML
    private Tab q5tab;

    @FXML
    private Button returnButton;

    @FXML
    private Tab submitTab;

    @FXML
    private TabPane tabPane;


    @FXML
    public boolean questionAnswered(int index){
        switch(index){
            case 0:
                //first question is single choice
                if (q1AnswerGroup.getSelectedToggle().toString() != null){
                    return true;
                }
                else return false;
            case 1:
                //second question is multiple choice
                if (q2ans1.isSelected() || q2ans2.isSelected() || q2ans3.isSelected() || q2ans4.isSelected()){
                    return true;
                }
                else return false;
            case 2:
               //third question is drop down menu

            case 3:
                //fourth question is single choice
                if (q4AnswerGroup.getSelectedToggle().toString() != null){
                    return true;
                }
                else return false;
            case 4:
                //fifth question is drag and drop
                return true;
            default: return false;
        }
    }

    @FXML
    private void submitTabViewable(){
        boolean allAnswered = true;
        for (int i=0; i<5; i++){
            if (!questionAnswered(i)){
                allAnswered = false;
            }
        }
        if (allAnswered == true){
            submitTab.setDisable(false);
        }
    }

    @FXML
    void quizSubmit(ActionEvent event) {

    }

    @FXML
    public void nextButtonPressed(ActionEvent event) {
        int index = tabPane.getSelectionModel().getSelectedIndex();

       if (index<5){
           tabPane.getSelectionModel().select(index+1);
       }
    }

    @FXML
    public void prevButtonPressed(ActionEvent event) {
        int index = tabPane.getSelectionModel().getSelectedIndex();

        if (index>0){
            tabPane.getSelectionModel().select(index-1);
        }
    }
    @FXML
    public void continuePressed(ActionEvent event){


    }

    // called by FXMLLoader to initialize the controller
    public void initialize() {
        q3box1.setItems(q3answers);
        q3box2.setItems(q3answers);
        q3box3.setItems(q3answers);
        q3box4.setItems(q3answers);


    }
}
