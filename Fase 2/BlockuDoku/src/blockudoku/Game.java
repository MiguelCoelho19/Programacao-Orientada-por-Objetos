/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Optional;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;


/**
 * Classe responsável pelo jogo todo
 * @author João e Miguel
 */
public class Game extends BorderPane implements Serializable {

    private FileHandler file;
    private transient Label lblPlayerName;
    private GameLogic gameLogic;
    private transient Label lblDifficulty;
    private SelfScores selfScores;
    private TopScores topScores;
    private String gameSaveName;
    private transient Label lblScore;

    public Game(String playerName, GameDifficulty difficulty) {
        this.lblPlayerName = new Label(playerName);
        this.lblDifficulty = new Label(difficulty.toString());
        gameLogic = new GameLogic(difficulty);
        file = new FileHandler();
        openFiles();

        build();
    }
    
    public Game(Game loadGame){
        super(loadGame);
    }

    /**
     * Método responsável por abrir os ficheiros das pontuações
     */
    private void openFiles() {
        selfScores = (SelfScores) file.getFile(getPlayerName());
        if (selfScores == null) {
            selfScores = new SelfScores();
        }
        topScores = (TopScores) file.getFile("TopScores");
        if (topScores == null) {
            topScores = new TopScores();
        }
    }

    /**
     * Método responsável pela construção de toda a janela
     */
    private void build() {
        HBox hBoxTop = new HBox();
        hBoxTop.setSpacing(20);
        hBoxTop.setPadding(new Insets(20));
        hBoxTop.setMinSize(this.getWidth(), this.getHeight());
        Label lblBlockuDoku = new Label("BLOCKU DOKU");
        customizeLbls(lblBlockuDoku);
        setLblBlockuDokuAnimation(lblBlockuDoku);
        hBoxTop.setAlignment(Pos.CENTER);
        hBoxTop.getChildren().add(lblBlockuDoku);

        //hBox.setBackground(new Background(new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY)));
        VBox vBoxRight = new VBox();
        buildVBoxRight(vBoxRight);
        
        VBox vBoxDown = new VBox();
        vBoxDown.setPadding(new Insets(10));
        vBoxDown.setSpacing(20);
        
        HBox hBoxLabels = new HBox();
        hBoxLabels.setPadding(new Insets(20));
        hBoxLabels.setSpacing(20);
        hBoxLabels.setAlignment(Pos.CENTER);
        customizeLbls(lblPlayerName);
        customizeLbls(lblDifficulty);
        hBoxLabels.getChildren().addAll(lblPlayerName, lblDifficulty);
        
        
        HBox hBoxButtons = new HBox();
        hBoxButtons.setSpacing(20);
        hBoxButtons.setPadding(new Insets(20));
        hBoxButtons.setAlignment(Pos.CENTER);
        Button btnSave = new Button("Salvar");
        customizeButton(btnSave);
        btnSave.setOnAction(e -> {
            askGameName();
            file.saveFile(this, gameSaveName);

        });

        Button btnCancel = new Button("Cancelar");
        customizeButton(btnCancel);

        btnCancel.setOnAction((ActionEvent event) -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Aviso!");
            alert.setContentText("Deseja mesmo sair?");
            alert.setHeaderText("Se sair sem gravar não poderá voltar a este jogo.");
            Optional<ButtonType> resultado = alert.showAndWait();
            if ((resultado.isPresent()) && resultado.get() == ButtonType.OK) {
                ((Stage) super.getScene().getWindow()).close();
            }
        });

        Button btnHelp = new Button("?");
        customizeButton(btnHelp);
        btnHelp.setOnAction(e -> {
            Stage stage = new Stage();
            stage.setTitle("Blocku Doku");
            stage.setScene(new Scene(new Instructions(), 600, 700));
            stage.showAndWait();
        });

        hBoxButtons.getChildren().addAll(btnSave, btnHelp, btnCancel);
        
        vBoxDown.getChildren().addAll(hBoxLabels, hBoxButtons);
        
        this.setBottom(vBoxDown);
        this.setCenter(gameLogic.getBoard());
        putRandomBlocks();
        this.setTop(hBoxTop);
        this.setRight(vBoxRight);
    }

    private void customizeLbls(Label lbl) {
        Font font;
        if (lbl.getText().equalsIgnoreCase("BLOCKU DOKU")) {
            font = new Font("Geometr 231 Hv BT", 40);
        } else {
            font = new Font("Geometr 231 Hv BT", 30);
        }

        lbl.setFont(font);
        lbl.setTextFill(Color.BLUE);
        lbl.setStyle("-fx-font-weight: bold");
        lbl.setAlignment(Pos.CENTER);
        //
    }
    
    private void setLblBlockuDokuAnimation(Label lbl){
        BlockuDokuAnimation animation = new BlockuDokuAnimation();
        animation.setAnimation(lbl);
    }

    private void customizeButton(Button btn) {
        Font font = new Font("Impact", 20);
        Background btnsBackGroundDefault = new Background(new BackgroundFill(Color.CORNFLOWERBLUE, CornerRadii.EMPTY, Insets.EMPTY));
        Background btnsBackGroundMouseOver = new Background(new BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY));

        if (btn.getText().equalsIgnoreCase("?")) {
            btn.setMinSize(30, 30);
        } else {
            btn.setMinSize(190, 30);
        }

        btn.setBackground(btnsBackGroundDefault);
        btn.setTextFill(Color.WHITE);
        btn.setFont(font);
        btn.setOnMouseEntered(e -> {
            btn.setBackground(btnsBackGroundMouseOver);
            btn.setTextFill(Color.CORNFLOWERBLUE);
            //btnNewGame.setBorder(new Border(BorderStroke.THIN));
            this.setCursor(Cursor.HAND);
        });
        btn.setOnMouseExited(e -> {
            btn.setBackground(btnsBackGroundDefault);
            btn.setTextFill(Color.WHITE);
            this.setCursor(Cursor.DEFAULT);
        });

    }

    /**
     * Constroi uma VBox que contém os blocos possíveis a serem jogados
     */
    private void putRandomBlocks() {
        this.setLeft(null);
        ArrayList<Block> blocks = gameLogic.generate3RandomBlocks();
        ArrayList<BlockIdentifier> ids = new ArrayList<>();
        VBox vBoxBlocks = new VBox();
        vBoxBlocks.setSpacing(10);
        vBoxBlocks.setPadding(new Insets(20));
        vBoxBlocks.setMinSize(30, 30);
        vBoxBlocks.setAlignment(Pos.CENTER);
        for (int i = 0; i < blocks.size(); i++) {
            ids.add(BlockIdentifier.values()[i]);
            blocks.get(i).setIdentifier(ids.get(i));
            vBoxBlocks.getChildren().addAll(new Label(ids.get(i).toString()), blocks.get(i).showBlock());
        }
        this.setLeft(vBoxBlocks);
    }
    
    /**
     * Constrói e costumiza a VBox que se situa na lado esquerdo da janela
     * @param vBox 
     */
    private void buildVBoxRight(VBox vBox) {
        vBox.setSpacing(10);
        vBox.setAlignment(Pos.CENTER);
        vBox.setPadding(new Insets(10));

        Label lblScoreText = new Label("Score: ");
        lblScore = new Label("" + gameLogic.getScore());

        HBox hBoxScore = new HBox();
        hBoxScore.setSpacing(10);
        hBoxScore.getChildren().addAll(lblScoreText, lblScore);

        Label lblMakePlayText = new Label("Faça a sua jogada:");
        TextField txtMakePlay = new TextField();
        txtMakePlay.setMaxWidth(50);

        HBox hBoxMakePlay = new HBox();
        hBoxMakePlay.setSpacing(10);
        hBoxMakePlay.getChildren().addAll(lblMakePlayText, txtMakePlay);

        Button btnMakePlay = new Button("Confirmar");
        btnMakePlay.setOnAction(e -> {
            if (gameLogic.makePlay(txtMakePlay.getText().toLowerCase())) {
                putRandomBlocks();
            }
            lblScore.setText(gameLogic.getScore() + "");
            if (!gameLogic.spaceAvailable()) {
                endGame();
            }
            txtMakePlay.setText("");
        });
        Button btnClear = new Button("Apagar");
        btnClear.setOnAction(e -> txtMakePlay.setText(""));

        HBox hBoxButtons = new HBox();
        hBoxButtons.setSpacing(10);
        hBoxButtons.setAlignment(Pos.CENTER);
        hBoxButtons.getChildren().addAll(btnMakePlay, btnClear);

        vBox.getChildren().addAll(hBoxScore, hBoxMakePlay, hBoxButtons);
    }

    
    /**
     * Método responsável por devolver o nome do jogador que se situa numa Label
     * @return nome do jogador
     */
    public String getPlayerName() {
        return lblPlayerName.getText();
    }

    /**
     * Método responsável por salvar a pontuação do jogador
     */
    private void endGame() {
        topScores.addTopScore(new ScoreInfo(getPlayerName(), gameLogic.getDifficulty(), gameLogic.getScore()));
        file.saveFile(topScores, "TopScores");

        selfScores.addSelfScore(new ScoreInfo(getPlayerName(), gameLogic.getDifficulty(), gameLogic.getScore()));
        file.saveFile(selfScores, getPlayerName());
        showLastScore();
    }

    /**
     * Método responsável por mostrar a pontuação final do jogador e de seguida
     * fechar a janela
     */
    private void showLastScore() {
        String str = "Que pena perdeste com " + gameLogic.getScore() + " pontos\n";
        gameLogic.callAlertDialog(AlertType.INFORMATION, "Fim do Jogo", str, "Obrigado por jogares!");
        ((Stage) super.getScene().getWindow()).close();
    }

    /**
     * Método responsável por perguntar ao utilizador qual é o nome com que quer 
     * que o jogo fique salvo
     */
    private void askGameName() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Salvar Jogo");
        dialog.setHeaderText("Intruduza um nome para salvar o jogo.");

        Optional<String> inserted = dialog.showAndWait();
        if (inserted.isPresent()) {
            if (!inserted.get().equals("")) {
                gameSaveName = inserted.get();
            } else {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setHeaderText("Erro ao salvar jogo");
                alert.setHeaderText("Erro");
                alert.setContentText("Não é possível guardar um jogo com o nome vazio.");
                alert.showAndWait();
            }
        } else {
            dialog.close();
        }

    }
}
