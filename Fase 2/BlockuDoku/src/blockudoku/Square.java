/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.Serializable;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 * Classe responsável por simular um quadrado
 * @author João e Miguel
 */
public class Square extends Rectangle implements Serializable{
    private int line;
    private int column;
    private transient SimpleBooleanProperty state;
    private boolean auxState;
    
    public Square(int line, int column){
        if(line>=1 && line<=9)
            this.line=line;
        if(column>=1 && column<=9)
            this.column=column;
        state = new SimpleBooleanProperty();
        state.set(false);
        state.addListener(new ChangeListener<Boolean>(){
            @Override
            public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue){
             newValue = auxState;
            }
        });
        this.visibleProperty().bindBidirectional(this.state);
        this.setWidth(25.1);
        this.setHeight(25.1);
        this.setFill(Color.BLUE);
        this.setVisible(false);
    }
    
    public Square(int line, int column, boolean state, boolean mainSquare){
        this(line,column);
        this.state.set(state);
        this.visibleProperty().bindBidirectional(this.state);
        if(mainSquare){
            this.setFill(Color.ORANGE);
        }
    }
    
    @Override
    public String toString(){return column+" - "+line;}
    
    
    /**
     * Método seletor do atributo line
     * @return line
     */
    public int getLine() {
        return line;
    }

    /**
     * Método seletor do atributo coluba
     * @return column
     */
    public int getColumn() {
        return column;
    }


    /**
     * Método seletor do estado do quadrado
     * @return state
     */
    public boolean getState() {
        return state.get();
    }
   

    /**
     * Método responsável por alterar o estado do quadrado
     */
    public void changeState() {
        state.set(!state.get());
    }
    
    /**
     * Método responsável por alterar o estado do quadrado para falso
     */
    public void setStateToFalse(){
        state.set(false);
    }
    


    @Override
    public int hashCode() {
        int hash = 7;
        hash = 31 * hash + this.line;
        hash = 31 * hash + this.column;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Square other = (Square) obj;
        if (this.line != other.line) {
            return false;
        }
        if (this.column != other.column) {
            return false;
        }
        return true;
    }

}
