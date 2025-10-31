import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.geometry.Pos;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.geometry.Insets;
import javafx.scene.image.Image;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Viewer extends Application {
    private Controller controller;
    private TextField fullExpressionField;
    private TextField currentField;

    private static final Font FONT_LARGE = Font.font("Times New Roman", FontWeight.BOLD, 25);
       private static final Font FONT_MEDIUM = Font.font("Times New Roman", FontWeight.BOLD, 20);
       private static final Font FONT_SMALL = Font.font("Times New Roman", FontWeight.BOLD, 18);

    @Override
    public void start(Stage primaryStage) {
        controller = new Controller(this);

        Font fontCurrent = Font.font("Times New Roman", FontWeight.BOLD, 25);
        Font fontFull = Font.font("Times New Roman", FontWeight.BOLD, 15);

        fullExpressionField = new TextField();
        fullExpressionField.setEditable(false);
        fullExpressionField.setAlignment(Pos.CENTER_RIGHT);
        fullExpressionField.setFont(FONT_SMALL);
        fullExpressionField.setStyle("-fx-background-color: white;");

        currentField = new TextField();
        currentField.setEditable(false);
        currentField.setAlignment(Pos.CENTER_RIGHT);
        currentField.setFont(FONT_LARGE);
        currentField.setStyle("-fx-background-color: white;");

        Button buttonOpenParenthesis = new Button("(");
        buttonOpenParenthesis.setPrefSize(60,60);
        buttonOpenParenthesis.setFont(FONT_MEDIUM);
        buttonOpenParenthesis.setStyle("-fx-background-color: dodgerblue; -fx-text-fill: white;");
        buttonOpenParenthesis.setOnAction(controller);

        Button buttonCloseParenthesis = new Button(")");
        buttonCloseParenthesis.setPrefSize(60,60);
        buttonCloseParenthesis.setFont(FONT_MEDIUM);
        buttonCloseParenthesis.setStyle("-fx-background-color: dodgerblue; -fx-text-fill: white;");
        buttonCloseParenthesis.setOnAction(controller);

        Button buttonClear = new Button("C");
        buttonClear.setPrefSize(60,60);
        buttonClear.setFont(FONT_MEDIUM);
        buttonClear.setStyle("-fx-background-color: dodgerblue; -fx-text-fill: white;");
        buttonClear.setOnAction(controller);

        Button buttonDelete = new Button("<=");
        buttonDelete.setPrefSize(60,60);
        buttonDelete.setFont(FONT_MEDIUM);
        buttonDelete.setStyle("-fx-background-color: dodgerblue; -fx-text-fill: white;");
        buttonDelete.setOnAction(controller);

        Button buttonSeven = new Button("7");
        buttonSeven.setPrefSize(60,60);
        buttonSeven.setFont(FONT_MEDIUM);
        buttonSeven.setStyle("-fx-background-color: darkblue; -fx-text-fill: white;");
        buttonSeven.setOnAction(controller);

        Button buttonEight = new Button("8");
        buttonEight.setPrefSize(60,60);
        buttonEight.setFont(FONT_MEDIUM);
        buttonEight.setStyle("-fx-background-color: darkblue; -fx-text-fill: white;");
        buttonEight.setOnAction(controller);

        Button buttonNine = new Button("9");
        buttonNine.setPrefSize(60,60);
        buttonNine.setFont(FONT_MEDIUM);
        buttonNine.setStyle("-fx-background-color: darkblue; -fx-text-fill: white;");
        buttonNine.setOnAction(controller);

        Button buttonDivide = new Button("/");
        buttonDivide.setPrefSize(60,60);
        buttonDivide.setFont(FONT_MEDIUM);
        buttonDivide.setStyle("-fx-background-color: dodgerblue; -fx-text-fill: white;");
        buttonDivide.setOnAction(controller);

        Button buttonFour = new Button("4");
        buttonFour.setPrefSize(60,60);
        buttonFour.setFont(FONT_MEDIUM);
        buttonFour.setStyle("-fx-background-color: darkblue; -fx-text-fill: white;");
        buttonFour.setOnAction(controller);

        Button buttonFive = new Button("5");
        buttonFive.setPrefSize(60,60);
        buttonFive.setFont(FONT_MEDIUM);
        buttonFive.setStyle("-fx-background-color: darkblue; -fx-text-fill: white;");
        buttonFive.setOnAction(controller);

        Button buttonSix = new Button("6");
        buttonSix.setPrefSize(60,60);
        buttonSix.setFont(FONT_MEDIUM);
        buttonSix.setStyle("-fx-background-color: darkblue; -fx-text-fill: white;");
        buttonSix.setOnAction(controller);

        Button buttonMulti = new Button("*");
        buttonMulti.setPrefSize(60,60);
        buttonMulti.setFont(FONT_MEDIUM);
        buttonMulti.setStyle("-fx-background-color: dodgerblue; -fx-text-fill: white;");
        buttonMulti.setOnAction(controller);

        Button buttonOne = new Button("1");
        buttonOne.setPrefSize(60,60);
        buttonOne.setFont(FONT_MEDIUM);
        buttonOne.setStyle("-fx-background-color: darkblue; -fx-text-fill: white;");
        buttonOne.setOnAction(controller);

        Button buttonTwo = new Button("2");
        buttonTwo.setPrefSize(60,60);
        buttonTwo.setFont(FONT_MEDIUM);
        buttonTwo.setStyle("-fx-background-color: darkblue; -fx-text-fill: white;");
        buttonTwo.setOnAction(controller);

        Button buttonThree = new Button("3");
        buttonThree.setPrefSize(60,60);
        buttonThree.setFont(FONT_MEDIUM);
        buttonThree.setStyle("-fx-background-color: darkblue; -fx-text-fill: white;");
        buttonThree.setOnAction(controller);

        Button buttonMinus = new Button("-");
        buttonMinus.setPrefSize(60,60);
        buttonMinus.setFont(FONT_MEDIUM);
        buttonMinus.setStyle("-fx-background-color: dodgerblue; -fx-text-fill: white;");
        buttonMinus.setOnAction(controller);

        Button buttonZero = new Button("0");
        buttonZero.setPrefSize(60,60);
        buttonZero.setFont(FONT_MEDIUM);
        buttonZero.setStyle("-fx-background-color: darkblue; -fx-text-fill: white;");
        buttonZero.setOnAction(controller);

        Button buttonComma = new Button(",");
        buttonComma.setPrefSize(60,60);
        buttonComma.setFont(FONT_MEDIUM);
        buttonComma.setStyle("-fx-background-color: dodgerblue; -fx-text-fill: white;");
        buttonComma.setOnAction(controller);

        Button buttonEquals = new Button("=");
        buttonEquals.setPrefSize(60,60);
        buttonEquals.setFont(FONT_MEDIUM);
        buttonEquals.setStyle("-fx-background-color: dodgerblue; -fx-text-fill: white;");
        buttonEquals.setOnAction(controller);

        Button buttonPlus = new Button("+");
        buttonPlus.setPrefSize(60,60);
        buttonPlus.setFont(FONT_MEDIUM);
        buttonPlus.setStyle("-fx-background-color: dodgerblue; -fx-text-fill: white;");
        buttonPlus.setOnAction(controller);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);

        grid.add(buttonOpenParenthesis, 0, 0);
        grid.add(buttonCloseParenthesis, 1, 0);
        grid.add(buttonClear, 2, 0);
        grid.add(buttonDelete, 3, 0);

        grid.add(buttonSeven, 0, 1);
        grid.add(buttonEight, 1, 1);
        grid.add(buttonNine, 2, 1);
        grid.add(buttonDivide, 3, 1);

        grid.add(buttonFour, 0, 2);
        grid.add(buttonFive, 1, 2);
        grid.add(buttonSix, 2, 2);
        grid.add(buttonMulti, 3, 2);

        grid.add(buttonOne, 0, 3);
        grid.add(buttonTwo, 1, 3);
        grid.add(buttonThree, 2, 3);
        grid.add(buttonMinus, 3, 3);

        grid.add(buttonZero, 0, 4);
        grid.add(buttonComma, 1, 4);
        grid.add(buttonEquals, 2, 4);
        grid.add(buttonPlus, 3, 4);


        VBox root = new VBox(10, fullExpressionField, currentField, grid);
        root.setPadding(new Insets(10));
        root.setStyle("-fx-background-color: lightblue;");

        Scene scene = new Scene(root, 300, 450);
        primaryStage.setTitle("RPN Calculator");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);

        try {
          Image icon = new Image(new FileInputStream("icon/app_icon.png"));
          primaryStage.getIcons().add(icon);
        } catch (FileNotFoundException e) {
          e.printStackTrace();
        }


        update("", "0");
        primaryStage.show();
    }

    public void update(String fullText, String currentText) {
        fullExpressionField.setText(fullText);
        currentField.setText(currentText);


        int length = currentText.length();
        if (length > 20) {
            currentField.setFont(FONT_SMALL);
        } else if (length > 15) {
            currentField.setFont(FONT_MEDIUM);
        } else {
            currentField.setFont(FONT_LARGE);
        }

        fullExpressionField.positionCaret(fullExpressionField.getText().length());
        currentField.positionCaret(currentField.getText().length());
    }
}
