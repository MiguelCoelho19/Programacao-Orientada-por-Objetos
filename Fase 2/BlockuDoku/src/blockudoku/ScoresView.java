/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.util.Optional;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

/**
 * Classe responsável por mostrar uma lista com as pontuações
 * @author João e Miguel
 */
public class ScoresView extends VBox {

    private SelfScores selfScores;
    private TopScores topScores;
    private FileHandler fileHandler;
    private TypeScores scoresType;
    private String playerName;
    ObservableList<String> items;
    Label lblPlayerName;
    public ScoresView(String playerName, TypeScores scoresType) {
        this.scoresType = scoresType;
        this.playerName = playerName;
        fileHandler = new FileHandler();

        build();

    }

    /**
     * Método responsável pela construção da janela
     */
    private void build() {
        setSpacing(20);
        setPadding(new Insets(20));
        setAlignment(Pos.CENTER);
        lblPlayerName = new Label();
        Label lblScoresType = new Label(scoresType.toString());

        ListView<String> scoresList = new ListView<>();
        items = FXCollections.observableArrayList();
        scoresList.setItems(items);
        showList();
        
        Button btnResetScores = new Button("Eliminar todas as pontuações");
        btnResetScores.setOnAction(e -> resetScores());

        getChildren().addAll(lblScoresType, lblPlayerName, scoresList, btnResetScores);
    }

    /**
     * Método responsável por eliminar todas as pontuações que estão na lista
     */
    public void resetScores() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Aviso!");
        alert.setContentText("Deseja mesmo eliminar todas as pontuações?");
        Optional<ButtonType> resultado = alert.showAndWait();
        if ((resultado.isPresent()) && resultado.get() == ButtonType.OK) {
            if (scoresType == scoresType.SELFSCORES) {
                selfScores.clearSelfScores();
                fileHandler.saveFile(selfScores, playerName);
                items.clear();
            } else {
                topScores.clearTopScores();
                fileHandler.saveFile(topScores, "TopScores");
                items.clear();
            }
        }
    }
    
    /**
     * Método responsável por popular a lista com todas as pontuações respetivas
     */
    public void showList(){
        if (scoresType == scoresType.SELFSCORES) {
            lblPlayerName = new Label("Pontuações do jogador: " + playerName);
            if (fileHandler.getFile(playerName) != null) {
                selfScores = new SelfScores(((SelfScores) fileHandler.getFile(playerName)).getSelfScores());
            } else {
                selfScores = new SelfScores();
            }
            for (ScoreInfo info : selfScores.getSelfScores()) {
                items.add(info.asPersonalScore());
            }
        } else {
            if (fileHandler.getFile("TopScores") != null) {
                topScores = new TopScores(((TopScores) fileHandler.getFile("TopScores")).getTopScores());
            } else {
                topScores = new TopScores();
            }
            for (ScoreInfo info : topScores.getTopScores()) {
                items.add(info.asTopScore());
            }
        }
    }
}
