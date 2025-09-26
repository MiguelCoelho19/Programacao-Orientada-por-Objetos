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
public class TopScoresFileHandler implements Serializable{

    private static final String filename = "topScores.txt";

    public TopScoresFileHandler() {
    }

    /**
     * Guarda num ficheiro as melhores pontuações
     * @param topScores
     * @throws IOException 
     */
    public void saveTopScores(TopScores topScores) throws IOException {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream(filename));
            oos.writeObject(topScores);
            oos.flush();
            oos.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Retorna um objeto do tipo "TopScores" que contém as melhores pontuações
     * @return
     * @throws NullPointerException 
     */
    public TopScores getTopScores() throws NullPointerException {
        TopScores ts = null;
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename));
            ts = (TopScores) ois.readObject();
            ois.close();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("");
        }

        return ts;
    }
}
