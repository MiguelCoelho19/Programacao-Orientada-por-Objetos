/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Classe responsável por todas as pontuações do jogador que tem o jogo iniciado
 * @author João e Miguel
 */
public class SelfScores implements Serializable{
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
     * Método responsável por eliminar todas as pontuações que existem na coleção
     */
    public void clearSelfScores(){
        selfScores.clear();
    }

    /**
     * Método seletor do atributo selfScores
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
