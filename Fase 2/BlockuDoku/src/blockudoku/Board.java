/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.Serializable;
import java.util.ArrayList;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

/**
 * Classe responsável por simular uma tabuleiro
 * @author João e Miguel
 */
public class Board extends GridPane implements Serializable{
    ArrayList<Square> squares;
    
    public Board() {
        squares = new ArrayList<>();
        build();
    }

    /**
     * Método responsável por criar o tabuleiro
     */
    private void build() {
        this.setMaxSize(300, 300);
        this.setMinSize(300, 300);
        this.setGridLinesVisible(true);
        this.setStyle("-fx-stroke : black");
        fillBoard();
    }

    /**
     * Método responsável por chamar os métodos para preencherem o tabuleiro
     */
    private void fillBoard() {
        fillBoardWithLettersAndNumbers();
        fillBoardWithSquares();
    }

    /**
     * Método responsável por preencher o tabuleiro com quadrados
     */
    private void fillBoardWithSquares() {
        for (int j = 1; j <= 9; j++) {
            for (int i = 1; i <= 9; i++) {
                Square square1 = new Square(i, j);
                Square square2 = new Square(i, j);
                square1.visibleProperty().bindBidirectional(square2.visibleProperty());
                this.add(square1, j, i);
                squares.add(square2);
            }
        }
    }

    /**
     * Método responsável por retornar o quadrado que se encontra nas coordenadas
     * (x,y)
     * @param x
     * @param y
     * @return objeto do tipo Square
     */
    public Square getSquare(int x, int y) {
        for (Square square: squares) {
            if (square != null) {
                if (square.getLine() == x && square.getColumn() == y) {
                    return square;
                }
            }
        }

        return null;
    }

    
    /**
     * Método responsável por preencher o tabuleiro na lateral esquerda com números
     * e na linha superior com letras
     */
    private void fillBoardWithLettersAndNumbers() {
        ArrayList<Label> labels = new ArrayList<>();

        Label lblA = new Label("A");
        Label lblB = new Label("B");
        Label lblC = new Label("C");
        Label lblD = new Label("D");
        Label lblE = new Label("E");
        Label lblF = new Label("F");
        Label lblG = new Label("G");
        Label lblH = new Label("H");
        Label lblI = new Label("I");

        Label lbl1 = new Label("1");
        Label lbl2 = new Label("2");
        Label lbl3 = new Label("3");
        Label lbl4 = new Label("4");
        Label lbl5 = new Label("5");
        Label lbl6 = new Label("6");
        Label lbl7 = new Label("7");
        Label lbl8 = new Label("8");
        Label lbl9 = new Label("9");

        labels.add(lblA);
        labels.add(lblB);
        labels.add(lblC);
        labels.add(lblD);
        labels.add(lblE);
        labels.add(lblF);
        labels.add(lblG);
        labels.add(lblH);
        labels.add(lblI);
        labels.add(lbl1);
        labels.add(lbl2);
        labels.add(lbl3);
        labels.add(lbl4);
        labels.add(lbl5);
        labels.add(lbl6);
        labels.add(lbl7);
        labels.add(lbl8);
        labels.add(lbl9);

        for (Label label : labels) {
            setLabelSize(label);
            this.setAlignment(Pos.CENTER);
        }

        for (int i = 0; i < 9; i++) {
            this.add(labels.get(i), i + 1, 0);
            this.add(labels.get(i + 9), 0, i + 1);
        }
    }

    private void setLabelSize(Label lbl) {
        lbl.setMinSize(25.1, 25.1);
        lbl.setAlignment(Pos.CENTER);
    }
}
