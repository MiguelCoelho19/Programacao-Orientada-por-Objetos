/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
/**
 * Classe responsável pelo tratamento de ficheiros
 * @author João e Miguel
 */
public class FileHandler implements Serializable{

    /**
     * Método responsável por guardar uma ficheiro do tipo Object
     * @param obj 
     * @param filename nome do ficheiro
     */
    public void saveFile(Object obj, String filename){
        try {
            ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream(filename+".txt"));
            oos.writeObject(obj);
            oos.flush();
            oos.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    
    /**
     * Método responsável ler um ficheiro e transformá-lo num objeto que será
     * retornado
     * @param filename nome do ficheiro
     * @return objeto
     */
    public Object getFile(String filename){
        Object obj = null;
        try {
            ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream(filename+".txt"));
            obj = (Object) ois.readObject();
            ois.close();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        return obj;
    }
    
    
    
}
