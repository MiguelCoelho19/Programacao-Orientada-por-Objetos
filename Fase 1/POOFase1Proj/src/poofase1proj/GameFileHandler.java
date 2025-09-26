/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package poofase1proj;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/**
 *
 * @author João
 */
public class GameFileHandler implements Serializable {
    private String filename;
    private String playerName;
    
    public GameFileHandler(String playerName){
        this.playerName=playerName;
        this.filename=playerName + "savedGame.txt";
    }
    
    public void saveGameFile(Game game){
        try{
            ObjectOutputStream oos = new ObjectOutputStream(
                                                new FileOutputStream(filename));
            oos.writeObject(game);
            oos.flush();
            oos.close();
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    
    public Game readSerializedGameFile(){
        Game game=null;
        try{
            ObjectInputStream ois = new ObjectInputStream(
                                                new FileInputStream(filename));
            game = (Game) ois.readObject();
            ois.close();
        }catch(IOException e){
            System.out.println("\nNão existe nenhum jogo salvo.\n");
        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        
        return game;
    }
}
