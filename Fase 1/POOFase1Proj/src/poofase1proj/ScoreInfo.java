package poofase1proj;

import java.io.Serializable;
import java.time.LocalDateTime;


/**
 *
 * @author João e Miguel
 */
public class ScoreInfo implements Serializable {

    private String playerName;
    private int score;
    private String difficulty;
    private String dateFormated;
    

    public ScoreInfo(String playerName, boolean difficulty, int score) {
        if (playerName != null && !playerName.isEmpty()) {
            this.playerName = playerName;
        } else {
            this.playerName = "desconhecido";
        }
        this.score = score;
        if (difficulty == true) {
            this.difficulty = "Avançado";
        } else {
            this.difficulty = "Básico";
        }
        LocalDateTime now = LocalDateTime.now();
        dateFormated = now.toString();
    }

    /**
     * Retorna uma String com a informação da pontuação que está nas melhores 10
     * pontuações
     * @return 
     */
    public String asTopScore() {
        String str = "Jogador: " + playerName + " | Data: " + dateFormated + 
                " | Dificuldade: " + difficulty + " | Pontuação: " + score; 
        return str;
    }
    
    /**
     * Retorna uma String com a informação da pontuação para as pontuações
     * pessoais
     * @return 
     */
    public String asPersonalScore() {
        String str = "Data: " + dateFormated + " | Dificuldade:  " + difficulty + " | Pontuação: " + score;
        return str;
    }

    /**
     * @return score
     */
    public int getScore() {
        return score;
    }

    
}
