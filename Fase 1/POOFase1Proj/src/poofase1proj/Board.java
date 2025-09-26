package poofase1proj;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Primeira Fase
 *
 * @author João e Miguel
 */
public class Board implements Serializable {

    private ArrayList<Square> board;
    private static int MAX_CAPACITY = 81;

    public Board() {
        board = new ArrayList<>();
        fillBoard();

    }

    @Override
    public String toString() {
        String str = "";
        for (int i = 0; i < 10; i++) {
            if (i == 0) {
                str += "		|0|A|B|C|D|E|F|G|H|I|";
            } else {
                str += "		|" + i + "|" + updateBoard(i);
            }
            str += "\n";
        }

        return str;
    }

    /**
     * Este metodo devolve a linha inserida para apresentar no jogo
     *
     * @param x, line
     * @return estado da linha inserida
     */
    private String updateBoard(int x) {
        String str = "";
        for (int y = 1; y < 10; y++) {
            Square square = getSquare(x, y);
            if (square != null) {
                if (square.isState() == true) {
                    str += "#";
                } else {
                    str += ".";
                }
                str += "|";
            }
        }
        return str;
    }

    /**
     * Este metodo devolve o square que estiver nas coordenadas inseridas
     *
     * @param line
     * @param column
     * @return square
     */
    public Square getSquare(int line, int column) {
        for (int i = 0; i < MAX_CAPACITY; i++) {
            if (board.get(i).getLine() == line && board.get(i).getColumn() == column) {
                return board.get(i);
            }
        }
        return null;
    }

    /**
     * Método responsável por encher o tabuleiro com todos os quadrados
     */
    private void fillBoard() {
        for (int x = 1; x < 10; x++) {
            for (int y = 1; y < 10; y++) {
                board.add(new Square(x, y));
            }
        }
    }

    /**
     * Devolve o atributo board
     *
     * @return ArrayList de Square
     */
    public ArrayList<Square> getBoard() {
        return board;
    }

    /**
     * Devolve o atributo board como booleans
     *
     * @return ArrayList de booleans
     */
    public ArrayList<Boolean> getBoardBoolean() {
        ArrayList<Boolean> booleans = new ArrayList<>();
        for (int i = 0; i < board.size(); i++) {
            booleans.add(board.get(i).isState());
        }
        return booleans;
    }

    /**
     * Metodo modificador do atributo board
     *
     * @param board
     */
    public void setBoard(ArrayList<Square> board) {
        this.board = board;
    }

    /**
     * Verifica se a linha esta "cheia"
     *
     * @param line
     * @return true se estiver "cheia", false se não
     */
    public boolean checkLine(int line) {
        for (int i = 0; i < board.size(); i++) {
            if (board.get(i).getLine() - 1 == line) {
                if (!board.get(i).isState()) {
                    break;
                } else if (board.get(i).getColumn() == 9) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Verifica se a coluna esta "cheia"
     *
     * @param column
     * @return true se estiver "cheia", false se não
     */
    public boolean checkColumn(int column) {
        for (int i = 0; i < board.size(); i++) {
            if (board.get(i).getColumn() - 1 == column) {
                if (!board.get(i).isState()) {
                    break;
                } else if (board.get(i).getLine() == 9) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Verifica se o quadrado esta "cheio", insira quanto superior esquerdo
     *
     * @param line, linha mais pequena do quadrado
     * @param column, coluna mais à esquerda do quadrado
     * @return true se estiver "cheio", false se não
     */
    public boolean checkSquare(int line, int column) {
        if ((line == 0 || line == 3 || line == 6) && (column == 0 || 
                column == 3 || column == 6)) {
            int idx = line * 9 + column;
            for (int i = 0; i < board.size(); i++) {
                if (i == idx || i == idx + 1 || i == idx + 2 || i == idx + 9 || 
                        i == idx + 10 || i == idx + 11 || i == idx + 18 || 
                        i == idx + 19 || i == idx + 20) {
                    if (!board.get(i).isState()) {
                        break;
                    } else if (i == idx + 20) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Elimina os quadrados da linha
     *
     * @param line
     */
    public void replaceLine(int line) {
        for (int i = 0; i < board.size(); i++) {
            if (board.get(i).getLine() - 1 == line) {
                board.get(i).setFalse();
            }
        }
    }

    /**
     * Elimina os quadrados da coluna
     *
     * @param column
     */
    public void replaceColumn(int column) {
        for (int i = 0; i < board.size(); i++) {
            if (board.get(i).getColumn() - 1 == column) {
                board.get(i).setFalse();
            }
        }
    }

    /**
     * Elimina os quadrados do quadrado 3x3, insira quanto superior esquerdo
     *
     * @param line, linha mais pequena do quadrado
     * @param column, coluna mais à esquerda do quadrado
     */
    public void replaceSquare(int line, int column) {
        int idx = line * 9 + column;
        for (int i = 0; i < board.size(); i++) {
            if (i == idx || i == idx + 1 || i == idx + 2 || i == idx + 9 || i == idx + 10 || i == idx + 11 || i == idx + 18 || i == idx + 19 || i == idx + 20) {
                board.get(i).setFalse();
            }
        }
    }

}
