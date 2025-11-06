package calculator;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Calculator extends Application
{

    // Declare TextField
    private TextField textfield;

    // Declare Number Buttons
    private Button zeroBtn, oneBtn, twoBtn, threeBtn, fourBtn, fiveBtn, sixBtn, sevenBtn, eightBtn, nineBtn, dotBtn;

    // Declare Operator Buttons
    private Button addBtn, subBtn, mulBtn, divBtn, powBtn, equalBtn;

    // Declare Function Buttons
    private Button sqrtBtn, logBtn, factBtn, recipBtn, signBtn;

    // Declare Memory Buttons
    private Button mAddBtn, mSubBtn, mRecallBtn, mClearBtn;

    //Declare Miscellaneous Buttons
    private Button clearBtn, txtBtn;

    public void start(Stage stage)
    {
        // TextField Initialization
        textfield = new TextField();
        textfield.setAlignment(Pos.CENTER);
        textfield.setPrefHeight(50);
        textfield.setEditable(false);

        // Buttons Initialization
        zeroBtn = new Button("0");
        oneBtn = new Button("1");
        twoBtn = new Button("2");
        threeBtn = new Button("3");
        fourBtn = new Button("4");
        fiveBtn = new Button("5");
        sixBtn = new Button("6");
        sevenBtn = new Button("7");
        eightBtn = new Button("8");
        nineBtn = new Button("9");
        dotBtn = new Button(".");

        addBtn = new Button("+");
        subBtn = new Button("-");
        mulBtn = new Button("*");
        divBtn = new Button("/");
        powBtn = new Button("^");
        equalBtn = new Button("=");

        sqrtBtn = new Button("√");
        logBtn = new Button("ln");
        factBtn = new Button("n!");
        recipBtn = new Button("1/x");
        signBtn = new Button("±");

        mAddBtn = new Button("M+");
        mSubBtn = new Button("M-");
        mRecallBtn = new Button("MR");
        mClearBtn = new Button("MC");

        clearBtn = new Button("C");
        txtBtn = new Button("TXT");

        // Setting Button Size
        Button[] buttoncollection =
                {
                zeroBtn, oneBtn, twoBtn, threeBtn, fourBtn, fiveBtn, sixBtn, sevenBtn, eightBtn, nineBtn, dotBtn,
                addBtn, subBtn, mulBtn, divBtn, powBtn, equalBtn, sqrtBtn, logBtn, factBtn, recipBtn, signBtn,
                mAddBtn, mSubBtn, mRecallBtn, mClearBtn,
                clearBtn, txtBtn
                };
        for (Button btn : buttoncollection)
        {
            btn.setPrefSize(70, 50);
        }

        // Creating GridPane Layout
        GridPane gridPane  = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setHgap(5);
        gridPane.setVgap(5);

        // Setting up Row Arrangements
        gridPane.add(sevenBtn, 0, 0);
        gridPane.add(eightBtn, 1, 0);
        gridPane.add(nineBtn, 2, 0);

        gridPane.add(sevenBtn, 0, 0);
        gridPane.add(eightBtn, 1, 0);
        gridPane.add(nineBtn, 2, 0);

        gridPane.add(sevenBtn, 0, 0);
        gridPane.add(eightBtn, 1, 0);
        gridPane.add(nineBtn, 2, 0);

        gridPane.add(sevenBtn, 0, 0);
        gridPane.add(eightBtn, 1, 0);
        gridPane.add(nineBtn, 2, 0);


    }

    public static void main(String[] args)
    {
        launch(args);
    }
}
