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
public class BlockI extends Block implements Serializable{

    public BlockI() {
        RandomGenerator rnd = new RandomGenerator();
        super.setRotation(rnd.getRandomNumber(1, 2));
        //=1 vertical =2 horizontal
    }
    
    public BlockI(int r) {
        super.setRotation(r);
    }    

    @Override
    public void setCoordinates(ArrayList<Square> board, int line, int column) {
        if (super.getRotation()==1) {
            for (int i = 0; i < 4; i++) {
                super.addCoordinate(super.getIndex(board, line+i, column));
            }
        } else {
            for (int i = 0; i < 4; i++) {
                super.addCoordinate(super.getIndex(board, line, column+i));
            }
        }
    }
    
    @Override
    public String getType(){
        return "BlockI";
    }

    @Override
    public String toString() {
        String str = "";
        if (super.getRotation() == 1) {
            str += "%\n#\n#\n#";
        } else {
            str += "%###";
        }
        return str;
    }
}
