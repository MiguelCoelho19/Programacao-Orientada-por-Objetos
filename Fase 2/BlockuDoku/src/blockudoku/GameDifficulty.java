/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.Serializable;

/**
 * Enumerado responsável por identificar qual a dificuladade do jogo
 * @author João e Miguel
 */
public enum GameDifficulty implements Serializable{
    BASIC, ADVANCED;
    
    @Override
    public String toString(){
        switch(this){
            case BASIC:
                return "Básico";
            default:
                return "Avançado";
        }   
    }
}
