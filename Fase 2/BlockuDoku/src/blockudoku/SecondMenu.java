/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/**
 * Classe responsável pelo o segundo menu
 * @author João e Miguel
 */
public class SecondMenu extends HBox{
    private String playerName;
    public SecondMenu(String playerName){
        build();
        this.playerName=playerName;
    }
    
    /**
     * Construtor que incia um jogo salvo
     * @param game 
     */
    public SecondMenu(Game game){
        startLoadGame(game);
    }
    
    /**
     * Método responsável pela construção do segundo menu
     */
    private void build(){
        this.setPadding(new Insets(20, 20, 20, 20));
        this.setSpacing(10);
        this.setAlignment(Pos.CENTER);
        
        Button btnBasicMode = new Button("Modo Básico");
        Button btnAdvancedMode = new Button("Modo Avançado");
        Button btnBack = new Button("Voltar");
        
        //Button btnBasicMode
        customizeButtons(btnBasicMode);
        btnBasicMode.setOnAction(e -> {
            startGame(GameDifficulty.BASIC);
        });
        
        
        //Button btnAdvancedMode
        customizeButtons(btnAdvancedMode);
        btnAdvancedMode.setOnAction(e -> {
            startGame(GameDifficulty.ADVANCED);
        });
        
        //Button btnBack
        customizeButtons(btnBack);
        btnBack.setOnAction(e->{
            ((Stage)super.getScene().getWindow()).close();
        });
        
        
        this.getChildren().addAll(btnBasicMode,btnAdvancedMode,btnBack);
    }
    
    /**
     * Método responsável por inciar um jogo na dificuldade recebida por parâmetro
     * @param difficulty 
     */
    private void startGame(GameDifficulty difficulty){
        Stage stage = new Stage();
            stage.setTitle("Blocku Doku");
            stage.setScene(new Scene(new Game(playerName, difficulty), 700, 600));
            stage.showAndWait();
            ((Stage)super.getScene().getWindow()).close();
    }
    
    /**
     * Método responsável por inciar o jogo recebido por parâmetro
     * @param game 
     */
    public void startLoadGame(Game game){
        Stage stage = new Stage();
            stage.setTitle("Blocku Doku");
            stage.setScene(new Scene(game, 700, 600));
            stage.showAndWait();
            ((Stage)super.getScene().getWindow()).close();
        
    }
    
    /**
     * Método responsável por costumizar o botão recebido por parâmetro
     * @param btn 
     */
    private void customizeButtons(Button btn){
        Font font = new Font("Impact", 20);
        Background btnsBackGroundDefault = new Background(new BackgroundFill(Color.CORNFLOWERBLUE, CornerRadii.EMPTY, Insets.EMPTY));
        Background btnsBackGroundMouseOver = new Background(new BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY));
        
        
        btn.setMinSize(190, 30);
        btn.setBackground(btnsBackGroundDefault);
        btn.setTextFill(Color.WHITE);
        btn.setFont(font);
        btn.setOnMouseEntered(e -> {
            btn.setBackground(btnsBackGroundMouseOver);
            btn.setTextFill(Color.CORNFLOWERBLUE);
            this.setCursor(Cursor.HAND);
        });
        btn.setOnMouseExited(e -> {
            btn.setBackground(btnsBackGroundDefault);
            btn.setTextFill(Color.WHITE);
            this.setCursor(Cursor.DEFAULT);
        });
    }
}
