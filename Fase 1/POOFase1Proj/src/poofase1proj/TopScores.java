package poofase1proj;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;

/**
 *
 * @author João e Miguel
 */
public class TopScores implements Serializable {

    private ArrayList<ScoreInfo> topScores;
    private static final int MAX_CAPACITY = 10;

    public TopScores(ArrayList<ScoreInfo> topScores) {
        this.topScores = topScores;
    }
    
    public TopScores() {
        this.topScores = new ArrayList<>();
    }

    /**
     * Adiciona a pontuação à coleção das melhores pontuações
     * @param score 
     */
    public void addTopScore(ScoreInfo score) {
        if (topScores.size() < MAX_CAPACITY) {
            topScores.add(score);
        } else {
            for (int i = MAX_CAPACITY-1; i >= 0; i--) { 
                if (topScores.get(i).getScore() < score.getScore()) {
                    topScores.remove(i);
                    topScores.add(score);
                    break;
                }              
            }
        }
        sortTopScores();
        
    }

    /**
     * Método seletor do atributo topScores
     * @return - arraylist de pontuações
     */
    public ArrayList<ScoreInfo> getTopScores() {
        return topScores;
    }

    /**
     * Ordena as pontuações de forma decresente
     */
    public void sortTopScores() {
        Collections.sort(topScores, new ScoreInfoComparator());
    }
}
