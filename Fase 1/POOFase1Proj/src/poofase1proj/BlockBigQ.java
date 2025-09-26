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
public class BlockBigQ extends Block implements Serializable{

    /*%##
      ###
      ###
     */
    @Override
    public void setCoordinates(ArrayList<Square> board, int line, int column) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                super.addCoordinate(super.getIndex(board, line+j, column+i));
            }
        }
    }

    @Override
    public String getType(){
        return "BlockBigQ";
    }
    
    @Override
    public String toString() {
        return "%##\n###\n###";
    }
}
