package poofase1proj;

import java.io.Serializable;
import java.util.Scanner;

/**
 *
 * @author João e Miguel
 */
public class InputReader implements Serializable{
    private Scanner reader;
    
    public InputReader(){
        reader= new Scanner(System.in);
    }
    
    public char getChar(String question) {
        if (question == null) {
            question = "";
        }

        System.out.print(question);

        char answer = reader.next().charAt(0);
        reader.nextLine();

        return answer;
    } 
    
    public String getText(String question){
        if(question==null){
            question="";
        }
        question+=": ";
        System.out.print(question);
        
        return reader.nextLine();
    }
}
