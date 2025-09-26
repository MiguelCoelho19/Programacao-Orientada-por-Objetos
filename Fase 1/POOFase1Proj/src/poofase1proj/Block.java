/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package poofase1proj;

import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author João
 */
public abstract class Block implements Serializable{

    private int rotation;
    private ArrayList<Square> coordinates;

    public Block() {
        RandomGenerator rnd = new RandomGenerator();
        rotation = rnd.getRandomNumber(1, 4);
        coordinates = new ArrayList<>();
    }

    /**
     * Este método verifica se há espaço no tabuleiro para o bloco nas coordenadas inseridas
     * @param board
     * @param line
     * @param column
     * @return 
     */
    public boolean spaceAvailable(ArrayList<Square> board, int line, int column) {
        if (!coordinates.isEmpty()) {
            coordinates.clear();
        }
        setCoordinates(board, line, column);
        for (int i = 0; i < coordinates.size(); i++) {
            if (coordinates.get(i) == null || coordinates.get(i).isState()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Método seletor do atributo rotation
     * @return rotation 
     */
    public int getRotation() {
        return rotation;
    }

    /**
     * Método modificador do atributo rotation
     * @param rotation 
     */
    public void setRotation(int rotation) {
        this.rotation = rotation;
    }

    @Override
    public abstract String toString();

    /**
     * Este metodo devolve o "Square" na posiçao inserida
     * @param board
     * @param line
     * @param column
     * @return 
     */
    public Square getIndex(ArrayList<Square> board, int line, int column) {
        if (coordinatesOutOfBounds(line, column)) {
            return null;
        }
        return board.get(line * 9 + column);
    }

    /**
     * Método seletor do atributo coordinates
     * @return ArrayList de Square
     */
    public ArrayList<Square> getCoordinates() {
        return coordinates;
    }

    /**
     * Este método adiciona à coleção "coordinates" um objeto do tipo "square"
     * @param square
     */
    public void addCoordinate(Square square) {
        coordinates.add(square);
    }

    /**
     * Método abstrato que, dependendo do tipo de bloco, irá colocar as 
     * coordenadas respetivas na coleção "coordinates"
     * @param board
     * @param line
     * @param column
     */
    protected abstract void setCoordinates(ArrayList<Square> board, int line, int column);
    
    /**
     * Método devolve nome/tipo do Bloco
     * @return nome/tipo do Bloco
     */
    protected abstract String getType();

    /**
     * Método responsável por adicionar o bloco ao tabuleiro
     * @param board
     * @param line
     * @param column
     * @return tabuleiro
     */
    public ArrayList<Square> addBlockToBoard(ArrayList<Square> board, int line, int column) {
        for (int i = 0; i < board.size(); i++) {
            for (int j = 0; j < coordinates.size(); j++) {
                if (board.get(i) == coordinates.get(j)) {
                    board.get(i).setState();
                }
            }
        }
        return board;
    }
    /**
     * Método que retorna o tamanho da coleção "coordenates", neste caso,
     * quantos objetos tem.
     * @return 
     */
    public int size() {
        return coordinates.size();
    }

    /**
     * Método que verifica se as coordenadas estão fora dos limites do 
     * tabuleiro
     * @param x
     * @param y
     * @return true caso estajam, falso caso não estejam
     */
    public boolean coordinatesOutOfBounds(int x, int y) {
        return x < 0 || x > 8 || y < 0 || y > 8;
    }

}
