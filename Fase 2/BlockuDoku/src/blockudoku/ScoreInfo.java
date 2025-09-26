/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Classe responsável pela informação da cada pontuação
 * @author João e Miguel
 */
public class ScoreInfo implements Serializable{
    private String playerName;
    private int score;
    private GameDifficulty difficulty;
    private String dateFormated;
    

    public ScoreInfo(String playerName, GameDifficulty difficulty, int score) {
        if (playerName != null && !playerName.isEmpty()) {
            this.playerName = playerName;
        } else {
            this.playerName = "desconhecido";
        }
        this.score = score;
        this.difficulty=difficulty;
        LocalDateTime now = LocalDateTime.now();
        dateFormated = now.toString();
    }

    /**
     * Método responsável por retornar uma String com a informação da pontuação 
     * que está nas melhores 10 pontuações
     * @return 
     */
    public String asTopScore() {
        String str = "Jogador: " + playerName + " | Data: " + dateFormated + 
                " | Dificuldade: " + difficulty + " | Pontuação: " + score; 
        return str;
    }
    
    /**
     * Método responsável por retornar uma String com a informação da pontuação
     * pessoal
     * @return 
     */
    public String asPersonalScore() {
        String str = "Data: " + dateFormated + " | Dificuldade:  " + difficulty + " | Pontuação: " + score;
        return str;
    }

    /**
     * Método seletor da pontuação
     * @return score
     */
    public int getScore() {
        return score;
    }

}
