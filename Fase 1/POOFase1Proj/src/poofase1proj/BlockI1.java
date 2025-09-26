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
public class BlockI1 extends Block implements Serializable{
    @Override
    public void setCoordinates(ArrayList<Square> board, int line, int column) {
        super.addCoordinate(super.getIndex(board, line, column));
    }
    
    @Override
    public String toString(){
        return "%";
    }
    
    @Override
    public String getType(){
        return "BlockI1";
    }
    
}
