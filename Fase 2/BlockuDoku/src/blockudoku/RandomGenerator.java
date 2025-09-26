/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.Serializable;
import java.util.Random;

/**
 * Classe responsável por gerar aleatóriamente números
 * @author João e Miguel
 */
public class RandomGenerator implements Serializable{
    private Random random;
    public RandomGenerator(){random = new Random();}
    
    /**
     * Método responsável por devolver um número inteiro aleatório
     * @param min
     * @param max
     * @return um número inteiro aleatório no intervalo [min,max]
     */
    public int getRandomNumber(int min, int max){
        return random.nextInt((max - min) + 1)+min;
    }
}
