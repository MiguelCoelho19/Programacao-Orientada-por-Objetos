package poofase1proj;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/**
 *
 * @author João e Miguel
 */
public class SelfScoresFileHandler implements Serializable{

    private String filename;

    public SelfScoresFileHandler(String playerName) {
        this.filename = playerName + "ScoresInfo.txt";
    }

    /**
     * Guarda um ficheiro com todas as pontuações respetivas para cada jogador
     * @param selfScores
     * @throws IOException 
     */
    public void saveSelfScores(SelfScores selfScores) throws IOException {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream(filename));
            oos.writeObject(selfScores);
            oos.flush();
            oos.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Retorna um objeto do tipo "SelfScores" que contém todas as pontuações
     * do jogador que tiver a usar a aplicação
     * @return
     * @throws NullPointerException 
     */
    public SelfScores getSelfScores() throws NullPointerException {
        SelfScores ss = null;
        try {
            ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream(filename));
            ss = (SelfScores) ois.readObject();
            ois.close();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("");
        }

        return ss;
    }
}
