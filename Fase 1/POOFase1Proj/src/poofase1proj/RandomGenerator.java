package poofase1proj;

import java.io.Serializable;
import java.util.Random;

/**
 * Esta classe server para gerar números aleatórios
 * @author João e Miguel
 */
public class RandomGenerator implements Serializable{
    private Random random;
    public RandomGenerator(){random = new Random();}
    
    /**
     * devolve um número inteiro aleatório
     * @param min
     * @param max
     * @return um número inteiro aleatório no intervalo [min,max]
     */
    public int getRandomNumber(int min, int max){
        return random.nextInt((max - min) + 1)+min;
    }
}
