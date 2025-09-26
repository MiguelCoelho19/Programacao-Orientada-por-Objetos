package poofase1proj;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;

/**
 *
 * @author João e Miguel
 */
public class SelfScores implements Serializable {

    private ArrayList<ScoreInfo> selfScores;
    
    public SelfScores(ArrayList<ScoreInfo> selfScores) {
        this.selfScores = selfScores;
    }

    public SelfScores() {
        this.selfScores = new ArrayList<>();
    }

    /**
     * Método responsável por adicionar uma pontuação à coleção
     * @param score 
     */
    public void addSelfScore(ScoreInfo score) {
        selfScores.add(score);
        sortSelfScores();
    }

    /**
     * 
     * @return a coleção de pontuações pessoais 
     */
    public ArrayList<ScoreInfo> getSelfScores() {
        return selfScores;
    }

    /**
     * Método responsável por ordenar as pontuações de forma decrescente
     */
    public void sortSelfScores() {
        Collections.sort(selfScores, new ScoreInfoComparator());
    }
}
