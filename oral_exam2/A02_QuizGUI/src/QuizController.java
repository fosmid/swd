import javafx.beans.InvalidationListener;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class QuizController {
    @FXML
    private ListView q5answerList;
    @FXML
    private Button upButton;
    @FXML
    private Button downButton;

    @FXML
    private CheckBox promiseCheckBox;

    @FXML
    public ImageView imgView;

    @FXML
    private ToggleGroup q1AnswerGroup;

    @FXML
    private CheckBox q2ans1;

    @FXML
    private CheckBox q2ans2;

    @FXML
    private CheckBox q2ans3;

    @FXML
    private CheckBox q2ans4;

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

    @FXML
    private ToggleGroup q4AnswerGroup;

    @FXML
    private Tab submitTab;

    @FXML
    private TabPane tabPane;
    @FXML
    private Tab q1tab;
    @FXML
    private Tab q2tab;
    @FXML
    private Tab q3tab;
    @FXML
    private Tab q4tab;
    @FXML
    private Tab q5tab;


    @FXML
    public boolean questionAnswered(int index){
        switch(index){
            case 0:
                //first question is single choice
                if (q1AnswerGroup.getSelectedToggle() != null){
                    return true;}
                else return false;
            case 1:
                //second question is multiple choice
                if (q2ans1.isSelected() || q2ans2.isSelected() || q2ans3.isSelected() || q2ans4.isSelected()){
                    return true;
                }
                else return false;
            case 2:
               //third question is drop down menu
                if (q3box1.getValue() != null && q3box2.getValue() != null &&
                        q3box3.getValue() != null && q3box4.getValue() != null){
                    return true;
                }
                else return false;

            case 3:
                //fourth question is single choice
                if (q4AnswerGroup.getSelectedToggle() != null){
                    return true;
                }
                else return false;
            case 4:
                //fifth question is drag and drop
                return true;
            default: return false;
        }
    }

    private boolean allAnswered(){
        boolean allAnswered = true;
        for (int i=0; i<5; i++){
            if (!questionAnswered(i)){
                allAnswered = false;
            }
        }
        if (allAnswered == true){
            return true;
        }
        else return false;
    }
    @FXML
    private void submitTabViewable(){
        boolean allAnswered = allAnswered();
        if (allAnswered == true){
            submitTab.setDisable(false);
        }
    }

    @FXML
    void quizSubmit(ActionEvent event) {
       if (!promiseCheckBox.isSelected()){
           promiseCheckBox.requestFocus();
           return;
       }
       if (!allAnswered()){
           //produce warning? submit anyway?

       }
       else{
           //int score = scoreQuiz();
           q1tab.setDisable(true);
           q2tab.setDisable(true);
           q3tab.setDisable(true);
           q4tab.setDisable(true);
           q5tab.setDisable(true);
           //or remove the tabs?
           //TODO: add another pane
       }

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
        if (submitTab.isDisabled()){
            //warning if not all answered, perhaps continue anyway?
        }
        else{
            tabPane.getSelectionModel().select(5);
        }
    }

    @FXML
    public void upPressed(ActionEvent e){
        if (q5answerList.getSelectionModel().getSelectedIndex() == -1){
            q5answerList.requestFocus();
        }
        else{
            int currentIndex = q5answerList.getSelectionModel().getSelectedIndex();
            if (currentIndex == 0){ return;}

            String currentItem = (String) q5answerList.getSelectionModel().getSelectedItem();
            String swappedItem = (String) q5answerList.getItems().get(currentIndex-1);

            q5answerList.getItems().set(currentIndex-1, currentItem);
            q5answerList.getSelectionModel().select(currentItem);
            q5answerList.getItems().set(currentIndex, swappedItem);
        }
    }

    @FXML
    public void downPressed(ActionEvent e){
        if (q5answerList.getSelectionModel().getSelectedIndex() == -1){
            q5answerList.requestFocus();
        }
        else{
            int currentIndex = q5answerList.getSelectionModel().getSelectedIndex();
            if (currentIndex == q5answerList.getItems().size()-1){ return;}

            String currentItem = (String) q5answerList.getSelectionModel().getSelectedItem();
            String swappedItem = (String) q5answerList.getItems().get(currentIndex+1);

            q5answerList.getItems().set(currentIndex+1, currentItem);
            q5answerList.getItems().set(currentIndex, swappedItem);
            q5answerList.getSelectionModel().select(currentItem);
        }
    }

    // called by FXMLLoader to initialize the controller
    public void initialize() {
        //initialize q3 comboboxes
        q3box1.setItems(q3answers);
        q3box2.setItems(q3answers);
        q3box3.setItems(q3answers);
        q3box4.setItems(q3answers);

        //initialize q5 image
        File file = new File("oral_exam2/A02_QuizGUI/src/earthlayers.png");
        Image image = new Image(file.toURI().toString());
        imgView.setImage(image);

        ObservableList<String> q5Answers = FXCollections.observableArrayList();
        q5Answers.add("Inner core");
        q5Answers.add("Outer core");
        q5Answers.add("Crust");
        q5Answers.add("Mantle");
        q5answerList.setItems(q5Answers);

;    }
}
