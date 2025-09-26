/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.Serializable;

/**
 *
 * @author João e Miguel
 */
public class BlockJ extends Block implements Serializable{
    /*=1        =2         =3         =4
      #        %##         %#        %
      #          #         #         ###
     %#                    #            */
    public BlockJ(){}
    
    /**
     * Método responsável por criar o bloco na sua forma inicial
     */
    @Override
    public void setCoordinates() {
        super.addCoordinates(2,0);
        super.addCoordinates(0,1);
        super.addCoordinates(1,1);
        super.addCoordinates(2,1);
    }

    @Override
    public String getType(){
        return "BlockJ";
    }
}
