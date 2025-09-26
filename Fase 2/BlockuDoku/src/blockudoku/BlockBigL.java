/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.Serializable;

/**
 *
 * @author João Mendes e Miguel Coelho 190221074
 * @version Fase 2
 */
public class BlockBigL extends Block implements Serializable{
    /*=1        =2         =3         =4
    %            #        %##        %##  
    #            #          #        #
    ###        %##          #        #*/
    
    public BlockBigL() {}  
    
    /**
     * Método responsável por criar o bloco na sua forma inicial
     */
    @Override
    public void setCoordinates() {
        super.addCoordinates(0, 0);
        super.addCoordinates(1, 0);
        super.addCoordinates(2, 0);
        super.addCoordinates(2, 1);
        super.addCoordinates(2, 2);
    }
    
    @Override
    public String getType(){
        return "BlockBigL";
    }

    
    
    


}
