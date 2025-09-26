/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.File;
import java.util.Optional;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.text.Font;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.stage.Stage;

/**
 * Classe responsável pelo menu principal
 * @author João e Miguel
 */
public class MainMenu extends VBox {

    private FileHandler fileHandler;
    private Player player;
    Label lblBlockuDoku;
    VBox vBoxButtons;

    public MainMenu() {
        fileHandler = new FileHandler();
        build();
    }

    /**
     * Método responsável por construir todo o menu principal
     */
    private void build() {
        askName(); 
        customizeLblBlockuDoku();    
        setLblBlockuDokuAnimation();
        this.setPadding(new Insets(20));
        this.setSpacing(20);
        this.setAlignment(Pos.CENTER);
        this.getChildren().add(lblBlockuDoku);
        createButtons();   
    }

    /**
     * Método responsável por customizar a Label que diz "BlockuDoku"
     */
    private void customizeLblBlockuDoku() {
        Font font = new Font("Geometr 231 Hv BT", 40);
        lblBlockuDoku = new Label("Blocku Doku");
        lblBlockuDoku.setFont(font);
        lblBlockuDoku.setTextFill(Color.BLUE);
        lblBlockuDoku.setStyle("-fx-font-weight: bold");
        lblBlockuDoku.setAlignment(Pos.CENTER);
        //
    }
    
    private void setLblBlockuDokuAnimation(){
        BlockuDokuAnimation animation = new BlockuDokuAnimation();
        animation.setAnimation(lblBlockuDoku);
    }

    /**
     * Método responsável por perguntar o nome do jogador
     */
    private void askName() {
        TextInputDialog dialog;
        dialog = new TextInputDialog("Intruduza aqui");
        dialog.setTitle("Bem-vindo");
        dialog.setHeaderText("Intruduza o seu nome");

        Optional<String> inserted = dialog.showAndWait();
        String name = "";
        if (inserted.isPresent()) {
            if (!inserted.get().equals("Intruduza aqui")) {
                name = inserted.get();
            }
        } else {
            System.exit(0);
        }
        player = new Player(name);
    }

    /**
     * Método responsável por criar todos os butões
     */
    private void createButtons() {

        Button btnNewGame = new Button("Novo Jogo");
        Button btnLoadGame = new Button("Carregar Jogo");
        Button btnShowTopScores = new Button("Top 10 Pontuações");
        Button btnShowSelfScores = new Button("Minhas Pontuações");
        Button btnInstructions = new Button("Instruções");
        Button btnExit = new Button("Sair");

        //Button btnNewGame
        customizeButtons(btnNewGame);
        btnNewGame.setOnAction(e -> {
            Stage stage = new Stage();
            stage.setTitle("Blocku Doku");
            stage.setScene(new Scene(new SecondMenu(player.getName()), 700, 200));
            stage.showAndWait();
        });
        //Button btnLoadGame
        customizeButtons(btnLoadGame);
        btnLoadGame.setOnAction(e -> {
            openLoadGame();
            
            /*
            String headerText = "Opção indisponível";
            String contentText = "Neste momento esta opção não se encontra disponível. ";
            DialogAlert alert = new DialogAlert(AlertType.INFORMATION, "Informação", headerText, contentText);
            alert.showAndWait();*/
        });
        //Button btnShowTopScores
        customizeButtons(btnShowTopScores);
        btnShowTopScores.setOnAction(e->openScoresList(TypeScores.TOPSCORES));
        
        //Button btnShowSelfScores
        customizeButtons(btnShowSelfScores);
        btnShowSelfScores.setOnAction(e->openScoresList(TypeScores.SELFSCORES));
        //Button btnInstructions
        customizeButtons(btnInstructions);
        btnInstructions.setOnAction(e -> {
            Stage stage = new Stage();
            stage.setTitle("Blocku Doku");
            stage.setScene(new Scene(new Instructions(), 600, 700));
            stage.showAndWait();
        });
        //Button btnExit
        customizeButtons(btnExit);
        btnExit.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                Alert alert = new Alert(AlertType.CONFIRMATION);
                alert.setTitle("Aviso!");
                alert.setContentText("Deseja mesmo sair?");
                Optional<ButtonType> resultado = alert.showAndWait();
                if ((resultado.isPresent()) && resultado.get() == ButtonType.OK) {
                    System.exit(0);
                }
            }
        });

        //Button btnShowScores
        this.getChildren().addAll(btnNewGame, btnLoadGame, btnShowTopScores, btnShowSelfScores, btnInstructions, btnExit);
    }

    /**
     * Método responsável por retormar o jogo escolhido pelo utilizador
     */
    private void openLoadGame(){
        FileChooser fileChooser = new FileChooser();
            ExtensionFilter extension = new ExtensionFilter("TXT file (*.txt)", "*.txt");
            fileChooser.getExtensionFilters().add(extension);
            File file = fileChooser.showOpenDialog(null);
            if(file!=null){
               Stage stage = new Stage();
               Game loadGame = (Game)fileHandler.getFile(file.getPath());
               stage.setScene(new Scene(new SecondMenu(loadGame), 700, 200));
            }
            
    }
    
    /**
     * Método responsável por customizar o botão recebido por parâmetro
     * @param btn 
     */
    private void customizeButtons(Button btn) {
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
     * Método responsável por abrir uma nova janela com a lista de pontuações
     * respetiva ao tipo de pontuação recebido por parâmetro
     * @param scoreType tipo de pontuação
     */
    public void openScoresList(TypeScores scoreType){
        Stage stage = new Stage();
        stage.setTitle(scoreType.toString());
        stage.setScene(new Scene(new ScoresView(player.getName(), scoreType), 500,300));
        stage.showAndWait();
    }
}
