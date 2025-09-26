/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.Serializable;

/**
 * Enumerado responsável por identificar cada bloco
 * @author João e Miguel
 */
public enum BlockIdentifier implements Serializable{
    A,B,C;
    
    @Override
    public String toString(){
        switch(this){
            case A:
                return "A";
            case B:
                return "B";
            default:
                return "C";
        }
    }
}
