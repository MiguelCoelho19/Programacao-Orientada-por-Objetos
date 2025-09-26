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
public class BlockZ extends Block implements Serializable{

    public BlockZ() {
        RandomGenerator rnd = new RandomGenerator();
        super.setRotation(rnd.getRandomNumber(1, 2));
    }
    
    public BlockZ(int r) {
        super.setRotation(r);
    }
    /*=1     =2
      %    
      ##     ##
       #    %#    */
    
    @Override
    public String getType(){
        return "BlockZ";
    }
    
    @Override
    public void setCoordinates(ArrayList<Square> board, int line, int column) {
        switch(super.getRotation()){
            case 1:
                super.addCoordinate(super.getIndex(board, line, column));
                super.addCoordinate(super.getIndex(board, line+1, column));
                super.addCoordinate(super.getIndex(board, line+1, column+1));
                super.addCoordinate(super.getIndex(board, line+2, column+1));
                break;
            case 2:
                super.addCoordinate(super.getIndex(board, line, column));
                super.addCoordinate(super.getIndex(board, line, column+1));
                super.addCoordinate(super.getIndex(board, line-1, column+1));
                super.addCoordinate(super.getIndex(board, line-1, column+2));
                break;
        }        
    } 

    @Override
    public String toString() {
        String str = "";
        switch (super.getRotation()) {
            case 1:
                str += "%\n##\n #";
                break;
            case 2:
                str += " ##\n%#";
                break;
        }
        return str;
    }
    
}
