/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.Serializable;
import java.util.ArrayList;
import javafx.geometry.Insets;
import javafx.scene.layout.GridPane;

/**
 * Classe abstrata responsável simular um bloco
 * @author João e Miguel
 */
public abstract class Block implements Serializable{

    private int rotation;
    private ArrayList<Coordinates> coordinates;
    private BlockIdentifier identifier;

    public Block() {    
        coordinates = new ArrayList<>();
        setCoordinates();
    }

    /**
     * Método seletor do atributo rotation
     *
     * @return rotation
     */
    public int getRotation() {
        return rotation;
    }

    /**
     * Método seletor do identificador do bloco
     * @return 
     */
    public BlockIdentifier getIdentifier() {
        return identifier;
    }

    /**
     * Método modificador do atributo rotation
     *
     * @param rotation
     */
    public void setRotation(int rotation) {
        this.rotation = rotation;
    }

    /**
     * Método modificador do identificador do bloco
     * @param identifier 
     */
    public void setIdentifier(BlockIdentifier identifier) {
        this.identifier = identifier;
    }

    /**
     * Método seletor das coordenadas do bloco
     * @return 
     */
    public ArrayList<Coordinates> getCoordinates() {
        return coordinates;
    }

    /**
     * Método responsável por devolver uma GridPane preenchida com a forma
     * do bloco
     * @return 
     */
    public GridPane showBlock() {
        GridPane block = new GridPane();
        block.setPadding(new Insets(5));
        boolean mainSquare = false;
        Coordinates mainCoordinate = getMainCoordinate();
        for (int i = 0; i < coordinates.size(); i++) {
            if (coordinates.get(i).getX() == mainCoordinate.getX()
                    && coordinates.get(i).getY() == mainCoordinate.getY()) {
                mainSquare = true;
            }
            int x = coordinates.get(i).getX();
            int y = coordinates.get(i).getY();
            block.add(new Square(x, y, true, mainSquare), y, x);
            mainSquare = false;
        }
        
        return block;
    }

    /**
     * Método responsável por devolver a coordenada mais a cima e à esquerda
     * do bloco (Coordenada principal)
     * @return coordenada princial (tipo Coordinates)
     */
    public Coordinates getMainCoordinate(){
        for (int y = 0; y < 4; y++) {
            for (int x = 0; x < 4; x++) {
                for (int i = 0; i < coordinates.size(); i++) {
                    if (coordinates.get(i).getX() == x && coordinates.get(i).getY() == y) {
                        return coordinates.get(i);
                    }
                }
            }
        }
        return null;
    }
    
    /**
     * Método responsável por retorna qual é a coordenada Y do bloco mais a cima
     * de todos
     * @return 
     */
    public int getUpperX(){
        for(int y=0; y<getMaxNumberOfRows();y++){
            for(int i=0; i<coordinates.size();i++){
                if(coordinates.get(i).getY()==y){
                    return y;
                }
            }
        }
        return -1;
    }

    /**
     * Método responsável por adicionar uma coordenada à coleção de coordenadas
     * @param x
     * @param y 
     */
    public void addCoordinates(int x, int y) {
        coordinates.add(new Coordinates(x, y));
    }

    /**
     * Método responsável por rodar o bloco
     */
    public void rotateBlock() {
        int max = getMaxNumberOfRows();
        for (Coordinates coord : coordinates) {
            int x = coord.getX();
            coord.setX(max - coord.getY() - 1);
            coord.setY(x);
        }
    }

    /**
     * Método responsável por retornar o número de linhas do bloco
     * @return número de linhas
     */
    public int getMaxNumberOfRows() {
        int max = 0;
        for (int i = 0; i < coordinates.size(); i++) {
            if (coordinates.get(i).getX() > max) {
                max = coordinates.get(i).getX();
            }
        }
        return max + 1;
    }

    /**
     * Método abstrato que, dependendo do tipo de bloco, irá colocar as
     * coordenadas respetivas na coleção "coordinates"
     */
    protected abstract void setCoordinates();

    /**
     * Método devolve nome/tipo do Bloco
     *
     * @return nome/tipo do Bloco
     */
    protected abstract String getType();

    /**
     * Método que retorna o tamanho da coleção "coordenates", neste caso,
     * quantos objetos tem.
     *
     * @return tamanho da coleção de coordenadas, ou seja, o número de quadrados
     * que o bloco contém
     */
    public int size() {
        return coordinates.size();
    }
}
