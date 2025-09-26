package poofase1proj;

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
