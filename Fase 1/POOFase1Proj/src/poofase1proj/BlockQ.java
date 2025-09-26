/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package poofase1proj;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Primeira Fase
 * @author João e Miguel
 */
public class BlockQ extends Block implements Serializable{
    //%#
    //##
    
    @Override
    public String getType(){
        return "BlockQ";
    }
    
    @Override
    public void setCoordinates(ArrayList<Square> board, int line, int column) {
        super.addCoordinate(super.getIndex(board, line, column));
        super.addCoordinate(super.getIndex(board, line+1, column));
        super.addCoordinate(super.getIndex(board, line, column+1));
        super.addCoordinate(super.getIndex(board, line+1, column+1));
    }
    
    @Override
    public String toString(){
        return "%#\n##";
    }
}
