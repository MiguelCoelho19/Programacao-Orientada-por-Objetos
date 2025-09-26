/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

/**
 * Enumerado responsável pelo tipo de pontuações
 * @author João
 */
public enum TypeScores {
    SELFSCORES, TOPSCORES;
    
    @Override
    public String toString(){
        switch(this){
            case SELFSCORES:
                return "Pontuações Pessoais";
            default:
                return "Top 10 Pontuações";
        }
    }
}
