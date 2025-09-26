package poofase1proj;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;

/**
 * Esta é a classe responsável por todo o funcionamento do jogo
 *
 * @author João e Miguel
 */
public class Game implements Serializable {

    private int score;
    private Board board;
    private ArrayList<Block> blocks;
    private static int MAX_CAPACITY = 3;
    private boolean dificulty;//true=avançado false=basico
    private boolean lost;
    private InputReader reader;
    private GameSavingFileHandler gameSavingFileHandler;
    private TopScoresFileHandler topScoresFile;
    private SelfScoresFileHandler selfScoresFile;
    private TopScores topScores;
    private SelfScores selfScores;
    private String playerName;

    public Game(boolean difficulty, String playerName) {
        board = new Board();
        score = 0;
        blocks = new ArrayList<>();
        this.dificulty = difficulty;
        generateBlocks();
        reader = new InputReader();
        this.playerName = playerName;

        topScoresFile = new TopScoresFileHandler();
        selfScoresFile = new SelfScoresFileHandler(playerName);
        gameSavingFileHandler = new GameSavingFileHandler(playerName);

        if (topScoresFile.getTopScores() != null) {
            topScores = new TopScores(topScoresFile.getTopScores().getTopScores());
        } else {
            topScores = new TopScores();
        }

        if (selfScoresFile.getSelfScores() != null) {
            selfScores = new SelfScores(selfScoresFile.getSelfScores().getSelfScores());
        } else {
            selfScores = new SelfScores();
        }
    }

    /**
     * Método responsável por gerar 3 blocos aleatórios
     */
    private void generateBlocks() {
        if (blocks.isEmpty()) {
            RandomGenerator rnd = new RandomGenerator();
            int x;
            do {
                x = rnd.getRandomNumber(1, 14);
                switch (x) {
                    case 1:
                        blocks.add(new BlockI());
                        break;
                    case 2:
                        blocks.add(new BlockQ());
                        break;
                    case 3:
                        blocks.add(new BlockT());
                        break;
                    case 4:
                        blocks.add(new BlockL());
                        break;
                    case 5:
                        blocks.add(new BlockJ());
                        break;
                    case 6:
                        blocks.add(new BlockS());
                        break;
                    case 7:
                        blocks.add(new BlockZ());
                        break;
                }
                if (dificulty) {
                    switch (x) {
                        case 8:
                            blocks.add(new BlockI1());
                            break;
                        case 9:
                            blocks.add(new BlockI2());
                            break;
                        case 10:
                            blocks.add(new BlockI3());
                            break;
                        case 11:
                            blocks.add(new BlockSmallL());
                            break;
                        case 12:
                            blocks.add(new BlockBigL());
                            break;
                        case 13:
                            blocks.add(new BlockBigT());
                            break;
                        case 14:
                            blocks.add(new BlockBigQ());
                            break;
                    }
                }
            } while (blocks.size() != MAX_CAPACITY);
        }
    }

    @Override
    public String toString() {
        String str = "**************************\n"
                + board
                + "\nBlocos a jogar:\n";
        char x = 'A';
        for (int i = 0; i < blocks.size(); i++) {
            str += "Bloco " + x + "\n\n";
            str += blocks.get(i) + "\n\n";
            x = (char) (x + 1);
        }
        return str;
    }

    /**
     * Este método verifica se há espaço no tabuleiro para o bloco nas coordenadas inseridas
     * @param block
     * @param line
     * @param column
     * @return true se houver espaço para o bloco, false senão houver
     */
    private boolean spaceAvailable(Block block, int line, int column) {
        return block.spaceAvailable(board.getBoard(), line, column);
    }

    /**
     * Método responsável por colocar o bloco no tabuleiro
     *
     * @param block
     * @param line
     * @param column
     * @param idx
     */
    private void addBlockToBoard(Block block, int line, int column, int idx) {
        if ((line >= 1 && line <= 9) && (column >= 1 && column <= 9) && block != null) {
            line -= 1;
            column -= 1;
            if (spaceAvailable(block, line, column)) {
                blocks.remove(idx);
                board.setBoard(block.addBlockToBoard(board.getBoard(), line, column));
            }
        }
    }

    /**
     * Método responsável por adicionar os respetivos pontos se uma linha(+36
     * pontos) ou uma coluna (+36pontos) ou um quadrado grande(+10 pontos) que é
     * composto por 9 quadrados
     */
    private void addPoints() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                boolean line = board.checkLine(i);
                boolean column = board.checkColumn(j);
                boolean square = board.checkSquare(i, j);
                if (column) {
                    board.replaceColumn(j);
                    score += 36;
                }
                if (line) {
                    board.replaceLine(i);
                    score += 36;
                }
                if (square) {
                    board.replaceSquare(i, j);
                    score += 10;
                }

            }
        }
    }

    /**
     * Método responsável por todo o jogo em sí
     */
    //No futuro, modificar este método de forma a ficar mais curto e melhor organizado
    //Passar todas as verificações de comandos para um método à parte
    //Dividir o código por métodos distintos
    public void play() {
        boolean cancel = false;
        do {
            generateBlocks();
            lost = false;
            ArrayList<Boolean> booleanos = new ArrayList<>();
            for (int i = 0; i < blocks.size(); i++) {
                for (int j = 0; j < 9; j++) {
                    for (int k = 0; k < 9; k++) {
                        if (spaceAvailable(blocks.get(i), j, k)) {
                            booleanos.add(true);
                        } else {
                            booleanos.add(false);
                        }
                    }
                }
            }
            if (allFalseElementsInArray(booleanos)) {
                lost = true;
                break;
            }
            if (!lost) {
                System.out.println(toString());
                String message = reader.getText("Indique a próxima jogada (Bloco-ColunaLinha)");
                if (message.equalsIgnoreCase("cancel")) {
                    String str = reader.getText("\nTem a certeza que quer sair?(sim/nao)");
                    if (answerValidation(str)) {
                        if (str.equalsIgnoreCase("Sim")) {
                            return;
                        }
                    } else {
                        System.out.println("\nInsira uma resposta válida");
                    }
                    lost = true;
                    cancel = true;
                } else if (message.equalsIgnoreCase("save")) {
                    try {
                        gameSavingFileHandler.saveGame(this);
                    } catch (IOException ex) {
                        System.out.println("Não foi possível salvar o jogo");
                    }
                } else if (message.equalsIgnoreCase("score")) {
                    System.out.println("Tu tens " + getScore() + " pontos");
                } else if (message.equalsIgnoreCase("help")) {
                    System.out.println(getControls());
                } else if (message.length() == 4 && validatePlay(message)) {
                    Block block = null;
                    char x = message.charAt(0);
                    int column = getNumberOfCoordinate(message.charAt(2));
                    int line = Character.getNumericValue(message.charAt(3));
                    switch (x) {
                        case 'A':
                        case 'a':
                            block = blocks.get(0);
                            makeAPlay(block, line, column, 0);
                            break;
                        case 'B':
                        case 'b':
                            block = blocks.get(1);
                            makeAPlay(block, line, column, 1);
                            break;
                        case 'C':
                        case 'c':
                            block = blocks.get(2);
                            makeAPlay(block, line, column, 2);
                            break;
                        default:
                            break;
                    }
                } else {
                    System.out.println("Comando inválido\n");
                }

            }
        } while (!lost);
        if (cancel) {
            System.out.println("Cancelaste o teu jogo");
        } else if (lost) {
            System.out.println("Que pena perdeste com " + getScore() + " pontos\n");
            topScores.addTopScore(new ScoreInfo(playerName, dificulty, getScore()));
            try {
                topScoresFile.saveTopScores(topScores);
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
            }

            selfScores.addSelfScore(new ScoreInfo(playerName, dificulty, getScore()));
            try {
                selfScoresFile.saveSelfScores(selfScores);
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    /**
     * Verifica se todos os elemetos do array sao falsos
     * @param ArrayList de booleanos
     * @return false se houver pelo menos um verdadeiro
     */
    private boolean allFalseElementsInArray(ArrayList<Boolean> booleanos) {
        for (Boolean boolean1 : booleanos) {
            if (boolean1) {
                return false;
            }
        }
        return true;
    }

    /**
     * Método responsável por devolver uma String com todos os comandos junto
     * com as suas explicações
     *
     * @return
     */
    private String getControls() {
        return "Cancel - sair do jogo sem gravar\n"
                + "Save   - gravar o jogo\n"
                + "Score  - visualizar a pontuaçao atual\n"
                + "Help   - visualizar controlos\n"
                + "Para jogar insira: \n"
                + "     (Letra do bloco)-(Coluna onde quer colocar o bloco)(Linha onde quer colocar o bloco)\n"
                + "     Ex:B-D3\n"
                + "     A coordenada que controla o bloco está marcada com \"%\"\n";
    }

    /**
     * Método responsável por fazer uma jogada
     *
     * @param block
     * @param line
     * @param column
     * @param idx
     */
    private void makeAPlay(Block block, int line, int column, int idx) {
        addBlockToBoard(block, line, column, idx);
        addPoints();
        if (!dificulty) {
            score += block.size();
        } else {
            score += block.size() * 2;
        }
    }

    //Métodos Seletores
    public ArrayList<Block> getBlocks() {
        return blocks;
    }

    public boolean getDificulty() {
        return dificulty;
    }

    public int getScore() {
        return score;
    }

    public boolean isLost() {
        return lost;
    }

    //Métodos Modificadores
    public void setBlocks(ArrayList<Block> blocks) {
        this.blocks = blocks;
    }

    public void setPoints(int points) {
        score = points;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    /**
     * Método responsável por validar se a resposta é válida
     *
     * @param word resposta
     * @return true se for igual a "sim" ou a "não", false caso contrário
     */
    private boolean answerValidation(String word) {
        return (word.equalsIgnoreCase("sim")
                || word.equalsIgnoreCase("nao"));
    }

    /**
     * Método responsável por validar se a linha esta entre 1 e 9 inclusive
     *
     * @param line linha
     * @return true se estiver, false caso contrário
     */
    private boolean validateLine(char line) {
        return !(line < '1' && line > '9');
    }

    /**
     * Método responsável por validar se a coluna esta entre 1 e 9 inclusive
     *
     * @param column coluna
     * @return true se estiver, false caso contrário
     */
    private boolean validateColumn(char column) {
        return !(column < 'A' && column > 'I' || column < 'a' && column > 'i');
    }

    /**
     * Método responsável por validar se o caracter recebido é um traço(-)
     *
     * @param trace
     * @return true se for, false caso contrário
     */
    private boolean validateTrace(char trace) {
        return !(trace != '-');
    }

    /**
     * Método responsável por retornar o número decimal do caracter recebido por
     * parâmetro, segundo o seu código ascii
     *
     * @param x
     * @return
     */
    private int getNumberOfCoordinate(char x) {
        int number = 0;
        if (x >= 'A' && x <= 'I') {
            number = x - 64;
        } else if (x >= 'a' && x <= 'i') {
            number = x - 96;
        }
        return number;
    }

    /**
     * Método responsável por validar se o bloco é válido (A/B/C)
     *
     * @param block
     * @return true se for, false se não for
     */
    private boolean validateBlock(char block) {
        return (block == 'A' || block == 'a'
                || block == 'B' || block == 'b'
                || block == 'C' || block == 'c');
    }

    /**
     * Método responsável por verificar se, caso o comando seja de por um bloco,
     * este seja válido
     *
     * @param play comando
     * @return True caso for, false caso contrário
     */
    private boolean validatePlay(String play) {
        return (validateBlock(play.charAt(0))
                && validateTrace(play.charAt(1))
                && validateLine(play.charAt(3))
                && validateColumn(play.charAt(2)));
    }

    /**
     * Método responsável por retornar o tabuleiro numa String
     * @return 
     */
    public String getBoard() {
        String str = "";
        for (Square s : board.getBoard()) {
            str += s.getLine();
            str += s.getColumn();
            if (s.isState()) {
                str += "#";
            } else {
                str += ".";
            }
            str += "-";
        }
        return str;
    }

}
