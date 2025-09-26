package poofase1proj;

import java.io.Serializable;

/**
 *
 * @author João e Miguel
 */
public class Square implements Serializable{
    private int line;
    private int column;
    private boolean state;
    
    public Square(int line, int column){
        if(line>=1 && line<=9)
            this.line=line;
        if(column>=1 && column<=9)
            this.column=column;
        state=false;
    }
    
    public Square(int line, int column, boolean state){
        if(line>=1 && line<=9)
            this.line=line;
        if(column>=1 && column<=9)
            this.column=column;
        this.state=state;
    }
    
    @Override
    public String toString(){return column+" - "+line;}
    
    
    /**
     * @return the line
     */
    public int getLine() {
        return line;
    }

    /**
     * @return the column
     */
    public int getColumn() {
        return column;
    }


    /**
     * @return the state
     */
    public boolean isState() {
        return state;
    }
   

    /**
     * Método responsável por alterar o estado do quadrado
     */
    public void setState() {
        state = !state;
    }
    
    public void setFalse(){
        state= false;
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
