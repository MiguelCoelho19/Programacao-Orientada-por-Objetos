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
public class BlockQ extends Block implements Serializable{
    /*%#
      ##
     */
    public BlockQ(){}
    
    /**
     * Método responsável por criar o bloco na sua forma inicial
     */
    @Override
    public void setCoordinates() {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                super.addCoordinates(i,j);
            }
        }
    }

    @Override
    public String getType(){
        return "BlockQ";
    }
}
