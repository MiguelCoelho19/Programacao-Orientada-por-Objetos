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
public class BlockI3 extends Block implements Serializable{

    public BlockI3() {
        RandomGenerator rnd = new RandomGenerator();
        super.setRotation(rnd.getRandomNumber(1, 2));
        //=1 vertical =2 horizontal
    }
    
    public BlockI3(int r) {
        super.setRotation(r);
    }
    
    @Override
    public String getType(){
        return "BlockI3";
    }
    
    
    @Override
    public void setCoordinates(ArrayList<Square> board, int line, int column) {
        if (super.getRotation()==1) {
            super.addCoordinate(super.getIndex(board, line, column));
            super.addCoordinate(super.getIndex(board, line+1, column));
            super.addCoordinate(super.getIndex(board, line+2, column));
        } else {
            super.addCoordinate(super.getIndex(board, line, column));
            super.addCoordinate(super.getIndex(board, line, column+1));
            super.addCoordinate(super.getIndex(board, line, column+2));
        }
    }
    
    @Override
    public String toString(){
        String str = "";
        if (super.getRotation() == 1) {
            str += "%\n#\n#";
        } else {
            str += "%##";
        }
        return str;
    }
    
}
