/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package poofase1proj;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.util.ArrayList;


/**
 *
 * @author João e Miguel
 */
public class GameSavingFileHandler implements Serializable{

    private String filename;
    private String playerName;

    public GameSavingFileHandler(String playerName) {
        this.filename=playerName + "SavedGame.txt";
        this.playerName=playerName;
    }
   
    /**
     * Método responsável por guardar o jogo num ficheiro
     * @param game
     * @throws IOException 
     */
    public void saveGame(Game game) throws IOException {
        try {
            File selfScoresFile = new File(filename);
            FileWriter writer = new FileWriter(selfScoresFile);
            BufferedWriter bufferedWriter = new BufferedWriter(writer);
            PrintWriter printWriter = new PrintWriter(bufferedWriter);
            printWriter.println(game.getBoard());
            printWriter.println(game.getScore());
            printWriter.println(game.getDificulty());
            ArrayList<Block> blocks = game.getBlocks();
            for (Block block : blocks) {
                printWriter.print(block.getRotation() + block.getType() + "-");
            }
            printWriter.println();
            printWriter.flush();
            printWriter.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Método responsável por retornar o jogo salvo pelo jogador que se encontra
     * a usar esta aplicação neste momento
     * @return
     * @throws NullPointerException 
     */
    public Game showGame() throws NullPointerException {
        File file = new File(filename);
        try {
            FileReader fr = new FileReader(file);
            BufferedReader bf = new BufferedReader(fr);
            String b = bf.readLine();
            String[] squaresString = b.split("-");
            int score = Integer.parseInt(bf.readLine());
            boolean dificulty = Boolean.parseBoolean(bf.readLine());
            String s = bf.readLine();
            String[] blocksString = s.split("-");
            Game game = new Game(dificulty, playerName);
            ArrayList<Square> squares = new ArrayList<>();
            for (String square : squaresString) {
                int line = square.charAt(0) - 48;
                int column = square.charAt(1) - 48;
                boolean state;
                if (square.charAt(2) == '#') {
                    state = true;
                } else {
                    state = false;
                }
                squares.add(new Square(line, column, state));
            }
            Board board = new Board();
            board.setBoard(squares);
            game.setBoard(board);
            game.setPoints(score);
            game.setBlocks(getBlocks(blocksString));
            bf.close();
            return game;

        } catch (IOException e) {
            System.out.println("\nNão existe nenhum registo de um jogo já aberto com o seu nome.\n");
            return null;
        }
    }

    /**
     * Verifica se o ficheiro que contém o jogo salvo do jogador, que está a usar 
     * a aplicação neste momento, existe.
     * @return true se existir, false senão
     */
    private boolean checkFileExists() {
        File temp;
        try {
            temp = File.createTempFile(playerName, ".txt");
            return temp.exists();
        } catch (IOException e) {
            return false;
        }
    }
    
    /**
     * Método responsável por eliminar o ficheiro com o jogo salvo
     */
    public void deleteFile(){
        if(checkFileExists()){
            File f=new File(filename);
            f.delete();
        }
    }
    
    
/**
 * Método responsável por converter um array de Strings para um 
 * ArrayList de blocos
 * @param strings
 * @return 
 */
    private ArrayList<Block> getBlocks(String[] strings) {
        ArrayList<Block> blocks = new ArrayList<>();
        int r;
        for (String s : strings) {
            r = s.charAt(0) - 48;
            switch (s.substring(1)) {
                case "BlockI":
                    blocks.add(new BlockI(r));
                    break;
                case "BlockQ":
                    blocks.add(new BlockQ());
                    break;
                case "BlockT":
                    blocks.add(new BlockT(r));
                    break;
                case "BlockL":
                    blocks.add(new BlockL(r));
                    break;
                case "BlockJ":
                    blocks.add(new BlockJ(r));
                    break;
                case "BlockS":
                    blocks.add(new BlockS(r));
                    break;
                case "BlockZ":
                    blocks.add(new BlockZ(r));
                    break;
                case "BlockI1":
                    blocks.add(new BlockI1());
                    break;
                case "BlockI2":
                    blocks.add(new BlockI2(r));
                    break;
                case "BlockI3":
                    blocks.add(new BlockI3(r));
                    break;
                case "BlockSmallL":
                    blocks.add(new BlockSmallL(r));
                    break;
                case "BlockBigL":
                    blocks.add(new BlockBigL(r));
                    break;
                case "BlockBigT":
                    blocks.add(new BlockBigT(r));
                    break;
                case "BlockBigQ":
                    blocks.add(new BlockBigQ());
                    break;
            }

        }
        return blocks;
    }
    
    //Código que seria usado se usássemos a serialização
    //No futuro, modificiar o programa de forma a ser possível usar este código 
    /*public void saveGameFile(Game game){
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
    }*/
}
