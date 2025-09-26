/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.Serializable;

/**
 * Classe responsável por simular uma coordenada
 * @author João e Miguel
 */
public class Coordinates implements Serializable{
    private int x,y;
    public Coordinates(int x, int y){
        this.x=x;
        this.y=y;
    }

    /**
     * Método seletor da coordenada X
     * @return coordenada x
     */
    public int getX() {
        return x;
    }

    /**
     * Método modificador da coordenada X
     * @param x int
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Método seletor da coordenada Y
     * @return the y
     */
    public int getY() {
        return y;
    }

    /**
     * Método modificador da coordenada Y
     * @param y int
     */
    public void setY(int y) {
        this.y = y;
    }
    
}
