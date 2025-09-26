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
public class BlockT extends Block implements Serializable{
        /*=1        =2         =3         =4
        %##         #          %          #
         #         %##         ##        %#
                               #          #*/
    
    
    
    public BlockT(){
    }
    
    public BlockT(int r){
        super.setRotation(r);
    }

    @Override
    public String getType() {
        return "BlockT";
    }
    
    @Override
    public void setCoordinates(ArrayList<Square> board, int line, int column) {
        switch(super.getRotation()){
            case 1:
                for (int i = 0; i < 3; i++) {
                    super.addCoordinate(super.getIndex(board, line, column+i));
                }
                super.addCoordinate(super.getIndex(board, line+1, column+1));
                break;
            case 2:
                for (int i = 0; i < 3; i++) {
                    super.addCoordinate(super.getIndex(board, line, column+i));
                }
                super.addCoordinate(super.getIndex(board, line-1, column+1));
                break;
            case 3:
                for (int i = 0; i < 3; i++) {
                    super.addCoordinate(super.getIndex(board, line+i, column));
                }
                super.addCoordinate(super.getIndex(board, line+1, column+1));
                break;
            case 4:
                super.addCoordinate(super.getIndex(board, line, column));
                super.addCoordinate(super.getIndex(board, line, column+1));
                super.addCoordinate(super.getIndex(board, line-1, column+1));
                super.addCoordinate(super.getIndex(board, line+1, column+1));
                break;
        }        
    }

    @Override
    public String toString() {
        String str = "";      
        switch (super.getRotation()) {
            case 1:
                str+="%##\n #";
                break;
            case 2:
                str+=" #\n%##";
                break;
            case 3:
                str+="%\n##\n#";
                break;
            case 4:
                str+=" #\n%#\n #";
                break;
        }
        return str;
    }
}
