package com.example.flipgame;

import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

import javafx.scene.control.Label;
import javafx.scene.text.Text;

import javax.swing.*;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

import javafx.animation.PauseTransition;
import javafx.scene.transform.Translate;
import javafx.util.Duration;

public class HelloController {
    @FXML
    private Label gameTxt;

    @FXML
    private GridPane gameGrid;

    @FXML
    private Label GameScore;

    @FXML
    private Button bt1, bt2, bt3, bt4, bt5, bt6, bt7, bt8, bt9, bt10, bt11, bt12, bt13, bt14, bt15, bt16;

    @FXML
    private ImageView congoGif;

    private final ArrayList<String> list = new ArrayList<>(Arrays.asList("&", "*", "#", "@", ":-)", ":-O"));
    private final ArrayList<Button> btns = new ArrayList<>();
    private final ArrayList<String> item= new ArrayList<>();

    Random rand = new Random();


    public void initialize(){
        btns.addAll(Arrays.asList(bt1, bt2, bt3, bt4, bt5, bt6, bt7, bt8, bt9, bt10, bt11, bt12, bt13, bt14, bt15, bt16));
        Random rand = new Random();
        for(int i=0; i<16; i++ ){
            String randomItem = list.get(rand.nextInt(list.size()));
            item.add(randomItem);
        }
    }

    private Button click1 = null;
    private Button click2 = null;
    private int sc = 0;

    @FXML
    private void handleCardClick(ActionEvent event) {
        Button clicked = (Button) event.getSource();
        int index = btns.indexOf(clicked);

        if (clicked.equals(click1)|| clicked.isDisabled()) return;

        clicked.setText(item.get(index));


        if(click1== null){
            click1= clicked;
            return;
        }else{
            click2= clicked;

            String item1= item.get(btns.indexOf(click1));
            String item2= item.get(btns.indexOf(click2));

            if(item1.equals(item2)){
                click1.setDisable(true);
                click2.setDisable(true);
                sc++;
                GameScore.setText("Score: "+ sc);
                if(sc>=1) {
                    congoGif.setVisible(true);
                    TranslateTransition tn = new TranslateTransition();
                    tn.setNode(congoGif);
                    tn.setDuration(Duration.millis(2000));
                    tn.setByX(200);
                    tn.setByY(150);
                    tn.play();

                }
                click1 = null;
                click2 = null;
            }else{
                PauseTransition pause = new PauseTransition(Duration.seconds(1));
                pause.setOnFinished(event1 -> {
                    click1.setText("Flip");
                    click2.setText("Flip");
                    click1 = null;
                    click2 = null;
                });
                pause.play();
            }
        }
    }

    @FXML
    private void restartHandle(ActionEvent event){
        sc=0;
        click1= null;
        click2= null;
        GameScore.setText("Score: 0");

        if(congoGif.isVisible()){
            TranslateTransition tn1= new TranslateTransition();
            tn1.setNode(congoGif);
            tn1.setDuration(Duration.millis(2000));
            tn1.setByX(-200);
            tn1.setByY(-150);
            congoGif.setVisible(false);
            tn1.play();

        }

        item.clear();
        for(int i=0; i<16; i++ ){
            String randomItem = list.get(rand.nextInt(list.size()));
            item.add(randomItem);
            btns.get(i).setText("Flip");
            btns.get(i).setDisable(false);
        }

    }

}
