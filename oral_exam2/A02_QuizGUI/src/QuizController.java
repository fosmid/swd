/**
 * Primary class for populating the Quiz application in MainApp. This class is connected to
 * a JavaFX fxml that defines and outlines the bulk of the GUI, and relies on this class to
 * complete population of some objects and internally used structures.
 * The quiz created by this class is a short 5 question quiz intended for an older elementary
 * school or young middle school audience. The question formats include a single answer radio
 * button selection, multiple answer combobox selection, fill in the blank with drop down menus,
 * and reorganizing lists in a ListView. Upon submission, the quiz is graded in the SCORE tab
 * and correct answers are revealed on the locked question tabs.

 * @author KJ Foster-Middleton
 */

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class QuizController {

    private double score = 0;
    /**
     * ListView object for displaying the answer items for question 5
     */
    @FXML
    private ListView q5answerList;

    /**
     * Checkbox acknowledging that all work on the quiz is quiz taker's own.
     * Quiz cannot be submitted without checking this box.
     */
    @FXML
    private CheckBox promiseCheckBox;

    /**
     * Image for reference in question 5.
     * Source: https://www.tes.com/teaching-resource/structure-of-the-earth-12330471
     */
    @FXML
    public ImageView imgView;

    /**
     * Group for the radio buttons in question 1.
     */
    @FXML
    private ToggleGroup q1AnswerGroup;

    /**
     * Checkbox for answer 1 in question 2
     */
    @FXML
    private CheckBox q2ans1;

    /**
     * Checkbox for answer 2 in question 2
     */
    @FXML
    private CheckBox q2ans2;

    /**
     * Checkbox for answer 3 in question 2
     */
    @FXML
    private CheckBox q2ans3;

    /**
     * Checkbox for answer 4 in question 2
     */
    @FXML
    private CheckBox q2ans4;


    /**
     * List of strings to populate drop down menu boxes in question3 with.
     */
    private final ObservableList<String> q3answers = FXCollections.observableArrayList("Hawaii", "tectonic", "magma", "Pacific");

    /**
     * First fill-in-the-blank in question 3
     */
    @FXML
    private ComboBox<String> q3box1;

    /**
     * Second fill-in-the-blank in question 3
     */
    @FXML
    private ComboBox<String> q3box2;

    /**
     * Third fill-in-the-blank in question 3
     */
    @FXML
    private ComboBox<String> q3box3;

    /**
     * Fourth fill-in-the-blank in question 3
     */
    @FXML
    private ComboBox<String> q3box4;

    /**
     * Toggle group for the radio buttons for question 4
     */
    @FXML
    private ToggleGroup q4AnswerGroup;

    /**
     * Text box that is visible if user tries to submit but all questions are not answered
     */
    @FXML
    private Label submitAnywayText;

    /**
     * Check box that user must check to submit quiz without all questions answered
     */
    @FXML
    private CheckBox submitAnyway;

    /**
     * Rectangle that appears and highlights the agreement checkbox
     * if user has not agreed to the statement about individual work
     */
    @FXML
    private Rectangle promiseHighlight;

    /**
     * TabPane frame for the entire quiz
     */
    @FXML
    private TabPane tabPane;

    /**
     * Rectangle indicating question 1 correct answer, revealed on quiz submission
     */
    @FXML
    private Rectangle q1correct2;
    /**
     * Rectangle indicating question 1 one of three wrong answers, revealed on quiz
     * submission if wrong answer is selected
     */
    @FXML
    private Rectangle q1wrong1;
    /**
     * Rectangle indicating question 1 one of three wrong answers, revealed on quiz
     * submission if wrong answer is selected
     */
    @FXML
    private Rectangle q1wrong3;
    /**
     * Rectangle indicating question 1 one of three wrong answers, revealed on quiz
     * submission if wrong answer is selected
     */
    @FXML
    private Rectangle q1wrong4;
    /**
     * List referencing all of the answer rectangles for question 1
     */
    private final List<Rectangle> q1Correct =new ArrayList<>();

    /**
     * Rectangle indicating one of three correct answers for question 2 (combobox)
     */
    @FXML
    private Rectangle q2cor1;

    /**
     * Rectangle indicating one of three correct answers for question 2 (combobox)
     */
    @FXML
    private Rectangle q2cor2;

    /**
     * Rectangle indicating one of three correct answers for question 2 (combobox)
     */
    @FXML
    private Rectangle q2cor3;
    /**
     * Rectangle indicating the wrong answer for question 2 (combobox)
     */
    @FXML
    private Rectangle q2wrong;

    /**
     * List of all the rectangles in order for question two, to reference them based on
     * answer selection.
     */
    private final List<Rectangle> q2Correct =new ArrayList<>();

    /**
     *  Rectangle for the first drop-down for question 3, to be colored red=wrong, green=correct
     *  according to answer selection
     */
    @FXML
    private Rectangle q3box1correct;
    /**
     * Rectangle for the second drop down for question 3, to be colored red=wrong, green=correct
     * according to answer selection
     */
    @FXML
    private Rectangle q3box2correct;
    /**
     * Rectangle for the third drop down for question 3, to be colored red=wrong, green=correct
     * according to answer selection
     */
    @FXML
    private Rectangle q3box3correct;
    /**
     * Rectangle for the fourth drop down for question 3, to be colored red=wrong, green=correct
     * according to answer selection
     */
    @FXML
    private Rectangle q3box4correct;
    /**
     * List of correct answers for the drop-down boxes, in order.
     */
    @FXML
    private Label q3correctAnsList;

    /**
     * List of all the rectangles in order for question four, to reference them based on
     * answer selection.
     */
    private final List<Rectangle> q4Correct = new ArrayList<>();
    /**
     * Rectangle indicating the correct answer (first radio button) for question 4
     */
    @FXML
    private Rectangle q4correct;
    /**
     * Rectangle indicating the 1st of 3 wrong answers for question 4, in position 2
     */
    @FXML
    private Rectangle q4wrong2;
    /**
     * Rectangle indicating the 2nd of 3 wrong answers for question 4, in position 3
     */
    @FXML
    private Rectangle q4wrong3;
    /**
     * Rectangle indicating the 3rd of 3 wrong answers for question 4, in position 4
     */
    @FXML
    private Rectangle q4wrong4;

    /**
     * List of all the rectangles in order for question 5, to reference them based on
     * answer selection.
     */
    private final List<Rectangle> q5Correct =new ArrayList<>();
    /**
     *  Rectangle for the 1st list position in q5, to be colored red=wrong, green=correct
     *  according to answer selection
     */
    @FXML
    private Rectangle q5cor1;
    /**
     *  Rectangle for the 2nd list position in q5, to be colored red=wrong, green=correct
     *  according to answer selection
     */
    @FXML
    private Rectangle q5cor2;
    /**
     *  Rectangle for the 3rd list position in q5, to be colored red=wrong, green=correct
     *  according to answer selection
     */
    @FXML
    private Rectangle q5cor3;
    /**
     *  Rectangle for the 4th list position in q5, to be colored red=wrong, green=correct
     *  according to answer selection
     */
    @FXML
    private Rectangle q5cor4;
    /**
     *  Button to move q5 list selection up in the order
     */
    @FXML
    private Button upButton;
    /**
     *  Button to move q5 list selection down in the order
     */
    @FXML
    private Button downButton;
    /**
     *  Label for score to be populated upon quiz submission
     */
    @FXML
    private Label scoreBox;
    /**
     * Tab to refer to the scoring tab, enabled after submission.
     */
    @FXML
    private Tab scoreTab;


    /**
     *
     * @param index integer for the question tab
     * @return boolean true if the question at the tab index given has been answered, false if it has not been
     */
    public boolean questionAnswered(int index){
        switch (index) {
            case 0 -> {
                //first question is single choice
                return q1AnswerGroup.getSelectedToggle() != null;
            }
            case 1 -> {
                //second question is multiple choice
                return q2ans1.isSelected() || q2ans2.isSelected() || q2ans3.isSelected() || q2ans4.isSelected();
            }
            case 2 -> {
                //third question is drop down menu
                return q3box1.getValue() != null && q3box2.getValue() != null &&
                        q3box3.getValue() != null && q3box4.getValue() != null;
            }
            case 3 -> {
                //fourth question is single choice
                return q4AnswerGroup.getSelectedToggle() != null;
            }
            case 4 -> {
                //fifth question is drag and drop
                return true;
            }
            default -> {
                return false;
            }
        }
    }

    /**
     * Calls the question answered function and iterates through all questions of the
     * @return true if ALL questions have been answered; false if not
     */
    private boolean allAnswered(){
        boolean allAnswered = true;
        //minus submit tab and score tab
        for (int i=0; i<tabPane.getTabs().size()-2; i++){
            if (!questionAnswered(i)){
                allAnswered = false;

            }
        }
        return allAnswered;
    }

    /**
     * Called upon checking the promise checkbox
     */
    @FXML
    private void promiseChecked(){
        promiseHighlight.setVisible(false);
    }

    /**
     * Called upon quiz submission; checks if promise checkbox is selected and all questions are answered.
     * If all questions are not answered, the user is asked if they wish to submit anyway. If yes, or if
     * all questions are answered, then the quiz is locked and scored through the disableAndScore function.
     */
    @FXML
    void quizSubmit() {
       if (!promiseCheckBox.isSelected()){
           promiseCheckBox.requestFocus();
           promiseHighlight.setVisible(true);
       }
       else if (promiseCheckBox.isSelected() && !allAnswered()){
           submitAnyway.setVisible(true);
           submitAnywayText.setVisible(true);
           if (promiseCheckBox.isSelected() && submitAnyway.isSelected()){
               disableAndScore();
           }
       }
       else{
           //int score = scoreQuiz();
           disableAndScore();
       }

    }

    /**
     * Disables the quiz after submission to disallow answer modification, and
     * checks answers for correctness, tallying the total score.
     */
    private void disableAndScore(){
        //Disable first question set
         q1AnswerGroup.getToggles().stream().map((toggle)->(ToggleButton)toggle).
                 forEach((toggleButton) -> toggleButton.setDisable(true));
         q1correct2.setVisible(true);
        List<ToggleButton> q1answers = new ArrayList<>();
        q1AnswerGroup.getToggles().stream().map((toggle)->(ToggleButton)toggle).
                forEach((toggleButton) -> q1answers.add(toggleButton));
        for (int i=0; i < q1answers.size(); i++){
            if (q1answers.get(i).isSelected()){
                q1Correct.get(i).setVisible(true);
            }
        }
        //score q1
        if (q1answers.get(1).isSelected()){score+=2; System.out.print("Q1 correct");}

         //Disable second question
        q2ans1.setDisable(true);
        q2ans2.setDisable(true);
        q2ans3.setDisable(true);
        q2ans4.setDisable(true);

        for (Rectangle rect : q2Correct){
            rect.setVisible(true);
        }

        //score q2
        if (q2ans1.isSelected()){score+=0.666;}
        if (q2ans3.isSelected()){score+=0.666;}
        if (q2ans4.isSelected()){score+=0.666;}

        //Disable third question and score
        q3box1.setDisable(true);
        if (Objects.equals(q3box1.getValue(), "tectonic")){q3box1correct.setVisible(true); score+=0.5;}
        else{q3box1correct.setStroke(Paint.valueOf("e10000")); q3box1correct.setVisible(true); }
        q3box2.setDisable(true);
        if (Objects.equals(q3box2.getValue(), "magma")){q3box2correct.setVisible(true); score+=0.5;}
        else{q3box2correct.setStroke(Paint.valueOf("e10000")); q3box2correct.setVisible(true); }
        q3box3.setDisable(true);
        if (Objects.equals(q3box3.getValue(), "Hawaii")){q3box3correct.setVisible(true); score+=0.5;}
        else{q3box3correct.setStroke(Paint.valueOf("e10000")); q3box3correct.setVisible(true); }
        q3box4.setDisable(true);
        if (Objects.equals(q3box4.getValue(), "Pacific")){q3box4correct.setVisible(true); score+=0.5;}
        else{q3box4correct.setStroke(Paint.valueOf("e10000")); q3box4correct.setVisible(true); }
        q3correctAnsList.setVisible(true);

        //Disable q4 and check
        q4AnswerGroup.getToggles().stream().map((toggle)->(ToggleButton)toggle).
                forEach((toggleButton) -> toggleButton.setDisable(true));
        q4correct.setVisible(true);
        List<ToggleButton> q4answers = new ArrayList<>();
        q4AnswerGroup.getToggles().stream().map((toggle)->(ToggleButton)toggle).
                forEach((toggleButton) -> q4answers.add(toggleButton));
        for (int i=1; i < q4answers.size(); i++){
            if (q4answers.get(i).isSelected()){
                q4Correct.get(i).setVisible(true);
            }
        }
        //score q4
        if (q4answers.get(0).isSelected()){score+=2; System.out.print("Q4 correct");}

        //disable q5 and score
        upButton.setDisable(true);
        downButton.setDisable(true);
        String[] q5correctAns = {"Crust", "Mantle", "Outer core", "Inner core"};
        for(int i=0; i<q5correctAns.length; i++){
            String answer = (String) q5answerList.getItems().get(i);
            String correct = q5correctAns[i];

            if (Objects.equals(answer, correct))
            {q5Correct.get(i).setVisible(true); score+=0.5;}
            else{q5Correct.get(i).setFill(Paint.valueOf("e100004f")); q5Correct.get(i).setVisible(true); }
        }

        //make scoretab visible and move to it
        scoreTab.setDisable(false);
        tabPane.getSelectionModel().select(6);

        String score_string = String.format("%.2f", score);
        scoreBox.setText(score_string);

    }

    /**
     * For navigating through tabs. This moves to the tab immediately following current.
     */
    @FXML
    public void nextButtonPressed() {
        int index = tabPane.getSelectionModel().getSelectedIndex();

       if (index<5){
           tabPane.getSelectionModel().select(index+1);
       }
    }

    /**
     * For navigating through tabs. This moves to the tab immediately prior to current.
     */
    @FXML
    public void prevButtonPressed() {
        int index = tabPane.getSelectionModel().getSelectedIndex();

        if (index>0){
            tabPane.getSelectionModel().select(index-1);
        }
    }

    /**
     * Button to continue to submission tab on the final question.
     */
    @FXML
    public void continuePressed(){
            tabPane.getSelectionModel().select(5);
    }

    /**
     * Button for reordering list items in the q5 list view. Moves the selected item up one place.
     */
    @FXML
    public void upPressed(){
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

    /**
     * Button for reordering list items in the q5 list view. Moves the selected item down one place.
     */
    @FXML
    public void downPressed(){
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

        q1Correct.add(q1wrong1);
        q1Correct.add(q1correct2);
        q1Correct.add(q1wrong3);
        q1Correct.add(q1wrong4);

        q2Correct.add(q2cor1);
        q2Correct.add(q2cor2);
        q2Correct.add(q2cor3);
        q2Correct.add(q2wrong);

        q4Correct.add(q4correct);
        q4Correct.add(q4wrong2);
        q4Correct.add(q4wrong3);
        q4Correct.add(q4wrong4);

        q5Correct.add(q5cor1);
        q5Correct.add(q5cor2);
        q5Correct.add(q5cor3);
        q5Correct.add(q5cor4);

        //initialize q3 comboboxes
        q3box1.setItems(q3answers);
        q3box2.setItems(q3answers);
        q3box3.setItems(q3answers);
        q3box4.setItems(q3answers);

        //initialize q5 image
        File file = new File("oral_exam2/A02_QuizGUI/src/earthlayers.png");
        Image image = new Image(file.toURI().toString());
        imgView.setImage(image);

        //populate q5 listview with answers
        ObservableList<String> q5Answers = FXCollections.observableArrayList();
        q5Answers.add("Inner core");
        q5Answers.add("Outer core");
        q5Answers.add("Crust");
        q5Answers.add("Mantle");
        q5answerList.setItems(q5Answers);
    }

}
