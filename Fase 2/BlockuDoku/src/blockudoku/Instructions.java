/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.Serializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

/**
 * Classe responsável por informar numa janela as instruções relativas ao jogo
 * BlockuDoku
 * @author João e Miguel
 */
public class Instructions extends VBox implements Serializable{

    private Font font1 = new Font("Geometr 231 Hv BT", 20);
    private Font font2 = new Font("calibri",16);

    public Instructions() {
        build();
    }

    /**
     * Método respnsável por construir a janela de instruções
     */
    private void build() {
        this.setPadding(new Insets(20, 20, 20, 20));
        this.setSpacing(20);
        this.setAlignment(Pos.CENTER);
        
        Label label1 = new Label("Menus");
        setLabel(label1);
        
        Label label2 = new Label("Jogo");
        setLabel(label2);
        
        Label menus = new Label();
        setMenu(menus);
        
        Label game = new Label();
        setGame(game);
        
        Button btnBack = new Button("Voltar");
        setButton(btnBack);
        
        this.getChildren().addAll(label1, menus, label2, game, btnBack);
    }
    
    private void setLabel(Label label){
        label.setFont(font1);
        label.setTextFill(Color.BLUE);
        label.setStyle("-fx-font-weight: bold");
    }
    
    
    private void setButton(Button btnBack){
        btnBack.setMinSize(190, 30);
        Font font = new Font("Impact", 20);
        Background btnsBackGroundDefault = new Background(new BackgroundFill(Color.CORNFLOWERBLUE, CornerRadii.EMPTY, Insets.EMPTY));
        Background btnsBackGroundMouseOver = new Background(new BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY));
        btnBack.setBackground(btnsBackGroundDefault);
        btnBack.setTextFill(Color.WHITE);
        btnBack.setFont(font);
        btnBack.setOnMouseEntered(e -> {
            btnBack.setBackground(btnsBackGroundMouseOver);
            btnBack.setTextFill(Color.CORNFLOWERBLUE);
            this.setCursor(Cursor.HAND);
        });
        btnBack.setOnMouseExited(e -> {
            btnBack.setBackground(btnsBackGroundDefault);
            btnBack.setTextFill(Color.WHITE);
            this.setCursor(Cursor.DEFAULT);
        });
        btnBack.setOnAction(e -> {
            ((Stage)super.getScene().getWindow()).close();
        });
    }

    /**
     * Instruções relativamente aos menus
     * @param text 
     */
    private void setMenu(Label text) {
        String s ="Se precionar o botão \"Novo Jogo\" será enviado para outro menu"
              + "\n onde poderá escolher a dificuldade em que quer jogar."
              + "\nApós escolher iniciar-se-á um novo jogo na dificuldade que escolheu"
              + "\n\"Carregar Jogo\" poderá escolher um jogo salvo anteriormente"
              + "\n\"Top 10 Pontuações\" será mostrado as 10 melhores pontuações registadas"
              + "\n\"Minhas Pontuações\" será mostrado todas as suas pontuações"
              + "\n\"Instruções\" virá a este ecrã"
              + "\n\"Sair\" será perguntado se quer fechar o programa";
        setText(text, s);
    }
    
    /**
     * Instruções relativamente ao como jogar o jogo BlockuDoku
     * @param text 
     */
    private void setGame(Label text) {
        String s ="O jogo tem apenas dois modos, básico e avançando,"
              + "\nque apenas altera a variedade dos blocos fornecidos e o sistema de pontuação"
              + "\nO objetivo sobreviver o máximo possível sem perder"
              + "\nmantendo sempre espaço disponivel para mais blocos"
              + "\nGanhe pontos inserindo os blocos no tabuleiro"
              + "\nPor cada ronda 3 blocos aleatórios com rotações aleatórias serão fornecidos"
              + "\nPara inserir um bloco, escreva"
              + "\n(a letra correspondente ao bloco)+“-”+(a coluna onde quer inserir o bloco)"
              + "\n+(a linha onde quer inserir o bloco), por exemplo: \"a-e3\""
              + "\nO quadrado que controla para inserir o bloco é o laranja"
              + "\nO bloco é apenas inserido se houver espaço"
              + "\nGanhe pontos extra completando linhas, colunas ou grandes quandrados completos";
        setText(text, s);
    }
    
    private void setText(Label text, String s){
        text.setText(s);
        text.setTextAlignment(TextAlignment.CENTER);
        text.setBackground(new Background(new BackgroundFill(javafx.scene.paint.Color.WHITE,CornerRadii.EMPTY, Insets.EMPTY)));
        text.setFont(font2);
    }   
}
