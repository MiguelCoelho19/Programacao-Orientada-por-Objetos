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
public class BlockBigL extends Block implements Serializable{

    public BlockBigL() {
    }
    public BlockBigL(int r) {
        super.setRotation(r);
    }

        /*=1        =2         =3         =4
        %          %##        %##          #  
        #            #        #            #
        ###          #        #          %##*/
    
    @Override
    public void setCoordinates(ArrayList<Square> board, int line, int column) {
        switch(super.getRotation()){
            case 1:
                for (int i = 0; i < 3; i++) {
                    super.addCoordinate(super.getIndex(board, line+i, column));
                }
                super.addCoordinate(super.getIndex(board, line+2, column+1));
                super.addCoordinate(super.getIndex(board, line+2, column+2));
                break;
            case 2:
                for (int i = 0; i < 3; i++) {
                    super.addCoordinate(super.getIndex(board, line+i, column+2));
                }
                super.addCoordinate(super.getIndex(board, line, column));
                super.addCoordinate(super.getIndex(board, line, column+1));
                break;
            case 3:
                for (int i = 0; i < 3; i++) {
                    super.addCoordinate(super.getIndex(board, line, column+i));
                }
                super.addCoordinate(super.getIndex(board, line+1, column));
                super.addCoordinate(super.getIndex(board, line+2, column));
                break;
            case 4:
                for (int i = 0; i < 3; i++) {
                    super.addCoordinate(super.getIndex(board, line, column+i));
                }
                super.addCoordinate(super.getIndex(board, line-1, column+2));
                super.addCoordinate(super.getIndex(board, line-2, column+2));
                break;
        }        
    }   
    
    @Override
    public String getType(){
        return "BlockBigL";
    }
    
    @Override
    public String toString() {
        String str = "";
        switch (super.getRotation()) {
            case 1:
                str += "%\n#\n###";
                break;
            case 2:
                str += "%##\n  #\n  #";
                break;
            case 3:
                str += "%##\n#\n#";
                break;
            case 4:
                str += "  #\n  #\n%##";
                break;
        }
        return str;
    }
    
}
