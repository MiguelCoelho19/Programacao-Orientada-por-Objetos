package poofase1proj;

import java.io.Serializable;

/**
 *
 * @author João e Miguel
 */
public class Player implements Serializable{

    private String name;
    
    /**
     * COnstrutor para objetos da classe Player
     *
     * @param name
     */
    public Player(String name) {
        if (name == null || name.isEmpty()) {
            this.name = "desconhecido";
        } else {
            this.name = name;
        }
    }

    /**
     *
     * @return name
     */
    public String getName() {
        return name;
    }
    
}
