/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.util.Comparator;

/**
 *
 * @author João e Miguel
 */
public class ScoreInfoComparator implements Comparator{
    @Override
    public int compare(Object o1, Object o2){
        if(o1 instanceof ScoreInfo && o2 instanceof ScoreInfo){
            return ((Integer)((ScoreInfo)o2).getScore()).compareTo((Integer)((ScoreInfo)o1).getScore());
        }
        return 0;
    }
}
