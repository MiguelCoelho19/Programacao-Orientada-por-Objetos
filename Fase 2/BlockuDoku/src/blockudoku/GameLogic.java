/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.Serializable;
import java.util.ArrayList;
import javafx.geometry.Insets;
import javafx.scene.control.Alert.AlertType;

/**
 * Classe responsável por toda a lógico do jogo BlockuDoku
 * @author João e Miguel
 */
public class GameLogic implements Serializable {

    private GameDifficulty difficulty;
    private ArrayList<Block> blocks;
    private Board board;
    private int score;

    public GameLogic(GameDifficulty difficulty) {
        this.difficulty = difficulty;
        blocks = new ArrayList<>();
        board = new Board();
        board.setPadding(new Insets(0, 20, 20, 20));
    }

    /**
     * Método seletor da pontuação
     * @return score
     */
    public int getScore() {
        return score;
    }

    /**
     * Método responsável por gerar 3 bloco aleatórios com rotações aleatórias
     * a cada ronda
     * @return 3 blocos aleatórios
     */
    public ArrayList<Block> generate3RandomBlocks() {
        RandomGenerator rnd = new RandomGenerator();
        if (blocks.isEmpty()) {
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
                if (difficulty == GameDifficulty.ADVANCED) {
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
            } while (blocks.size() != 3);

            for (Block block : blocks) {
                int rotation = rnd.getRandomNumber(1, 3);
                for (int i = 1; i <= rotation; i++) {
                    block.rotateBlock();
                }
            }
        }
        return blocks;
    }

    /**
     * Método seletor do atributo blocks
     * @return blocks
     */
    public ArrayList<Block> getBlocks() {
        return blocks;
    }

    /**
     * Método responsável por remover o bloco no índice "i" da coleção
     * @param i índice
     */
    public void removeBlock(int i) {
        blocks.remove(i);
    }
    
    /**
     * Método seletor do atributo board
     * @return board
     */
    public Board getBoard() {
        return board;
    }

    /**
     * Método seletor do atributo difficulty
     * @return 
     */
    public GameDifficulty getDifficulty() {
        return difficulty;
    }

    /**
     * Método responsável por realizar uma jogada caso esta seja válida.
     * Caso não seja será mostrada uma mensagem do porque esta ser inválida
     * @param play
     * @return verdadeiro caso a jogada tenha sido um sucesso, falso caso contrário
     */
    public boolean makePlay(String play) {
        try {
            if (!validatePlayText(play)) {
                showInvalidPlayAlert();
            } else {
                Block block = getBlock(getBlockIdentifier(play.charAt(0)));
                int line = play.charAt(3) - 48;
                int column = play.charAt(2) - 96;
                Coordinates mainCoord = block.getMainCoordinate();
                if (validatePlay(block, line, column)) {
                    removeBlock(play.charAt(0) - 97);
                    for (Coordinates coord : block.getCoordinates()) {
                        int newX = line + coord.getX() - mainCoord.getX();
                        int newY = column + coord.getY() - mainCoord.getY();
                        changeSquareState(newX, newY);
                    }
                    addPoints(block);
                } else {
                    throw new Exception();
                }
            }
            return true;
        } catch (IndexOutOfBoundsException | NullPointerException e) {
            String str = "O bloco que está a tentar colocar sai dos limites do tabuleiro."
                    + "\nVeja as instruções para ver como se faz";
            callAlertDialog(AlertType.INFORMATION, "Alerta", "Jogada Inválida", str);
        } catch (Exception e) {
            String str = "Não é possível colocar o bloco nesta posição pois não há espaço."
                    + "\nVeja as instruções para ver como se faz";
            callAlertDialog(AlertType.INFORMATION, "Alerta", "Jogada Inválida", str);
        }
        return false;
    }

    /**
     * Método responsável por validar se o bloco pode ser colocado nas coordenadas
     * (line,column)
     * @param block
     * @param line
     * @param column
     * @return verdadeiro se for válida,falso caso contrário 
     */
    private boolean validatePlay(Block block, int line, int column) {
        Coordinates mainCoord = block.getMainCoordinate();
        for (Coordinates coord : block.getCoordinates()) {
            int newX = line + coord.getX() - mainCoord.getX();
            int newY = column + coord.getY() - mainCoord.getY();
            if (newX <= 0 || newX > 9 || newY <= 0 || newY > 9) {
                return false;
            } else if (board.getSquare(newX, newY).getState()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Método responsável por mudar o estado do quadrado na coordenada(x,y)
     * @param x
     * @param y
     * @throws IndexOutOfBoundsException caso a coordenada esteja fora dos limites
     * @throws NullPointerException caso não existe nenhum quadrado na coordenada
     * @throws Exception caso o quadrado já esteja vísivel
     */
    public void changeSquareState(int x, int y) throws IndexOutOfBoundsException, NullPointerException, Exception {
        if (y == 0) {
            throw new IndexOutOfBoundsException();
        }
        Square square = this.board.getSquare(x, y);
        if (square.getState()) {
            throw new Exception();
        }
        this.board.getSquare(x, y).changeState();
    }

    /**
     * Método responsável por chamar um diálogo de alerta
     * @param alertType tipo de alerta
     * @param title título do diálogo
     * @param headerText informação
     * @param str descrição do porque ter sido chamado um diálogo de alerta
     */
    public void callAlertDialog(AlertType alertType, String title, String headerText, String str) {
        DialogAlert alert = new DialogAlert(alertType, title, headerText, str);
        alert.showAndWait();
    }

    /**
     * Método responsável por chamar um diálogo de alerta com a informação de
     * a jogada ser inválida
     */
    public void showInvalidPlayAlert() {
        String str = "Formato errado para fazer uma jogada ou não é possível colocar o bloco na posição desejada."
                + "\nVeja as instruções para ver como se faz";
        callAlertDialog(AlertType.INFORMATION, "Alerta", "Jogada Inválida", str);
    }

    /**
     * Método responsável por retornar o bloco com o identificador igual ao recebido
     * por parâmetro
     * @param id identificador do bloco
     * @return bloco
     */
    public Block getBlock(BlockIdentifier id) {
        for (Block block : blocks) {
            if (block.getIdentifier() == id) {
                return block;
            }
        }
        return null;
    }
    /**
     * Método responsável por retornar o identificador respetivo do caracter
     * recebido por parâmetro
     * @param c
     * @return identificador
     */
    public BlockIdentifier getBlockIdentifier(char c) {
        switch (c) {
            case 'a':
                return BlockIdentifier.A;
            case 'b':
                return BlockIdentifier.B;
            default:
                return BlockIdentifier.C;
        }
    }

    /**
     * Método responsável por adicionar os respetivos pontos se uma linha(+36
     * pontos) ou uma coluna (+36pontos) ou um quadrado grande(+10 pontos) que é
     * composto por 9 quadrados
     */
    private void addPoints(Block block) {
        if (difficulty == GameDifficulty.BASIC) {
            score += block.size();
        } else {
            score += block.size() * 2;
        }
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= 9; j++) {
                boolean line = checkLine(i);
                boolean column = checkColumn(j);
                boolean square = checkSquare(i, j);
                if (column) {
                    replaceColumn(j);
                    score += 36;
                }
                if (line) {
                    replaceLine(i);
                    score += 36;
                }
                if (square) {
                    replaceSquare(i, j);
                    score += 10;
                }

            }
        }
    }

    /**
     * Verifica se a linha esta "cheia"
     *
     * @param line
     * @return true se estiver "cheia", false se não
     */
    public boolean checkLine(int line) {
        for (int i = 1; i <= 9; i++) {
            Square s = board.getSquare(line, i);
            if (!s.getState()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Elimina os quadrados da linha
     *
     * @param line
     */
    public void replaceLine(int line) {
        for (int i = 1; i <= 9; i++) {
            changeSquareStateToFalse(line, i);
        }
    }

    /**
     * Verifica se a coluna esta "cheia"
     *
     * @param column
     * @return true se estiver "cheia", false se não
     */
    public boolean checkColumn(int column) {
        for (int i = 1; i <= 9; i++) {
            Square s = board.getSquare(i, column);
            if (!s.getState()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Elimina os quadrados da coluna
     *
     * @param column
     */
    public void replaceColumn(int column) {
        for (int i = 1; i <= 9; i++) {
            changeSquareStateToFalse(i, column);
        }
    }

    /**
     * Verifica se o quadrado esta "cheio", insira quanto superior esquerdo
     *
     * @param line, linha mais pequena do quadrado
     * @param column, coluna mais à esquerda do quadrado
     * @return true se estiver "cheio", false se não
     */
    public boolean checkSquare(int line, int column) {
        if ((line == 1 || line == 4 || line == 7)
                && (column == 1|| column == 4 || column == 7)){
            for (int i = line; i <= line+2; i++) {
                for (int j = column; j <= column+2; j++) {
                    Square s = board.getSquare(i, j);
                    if (!s.getState()) {
                        return false;
                    }
                }
            }
            return true;
        }else{
            return false;
        }
        
    }

    /**
     * Elimina os quadrados do quadrado 3x3, insira quanto superior esquerdo
     *
     * @param line, linha mais pequena do quadrado
     * @param column, coluna mais à esquerda do quadrado
     */
    public void replaceSquare(int line, int column) {
        for (int i = line; i <= line+2; i++) {
            for (int j = column; j <= column+2; j++) {
                changeSquareStateToFalse(i, j);
            }
        }
    }

    public void changeSquareStateToFalse(int x, int y) {
        this.board.getSquare(x, y).setStateToFalse();
    }

    /**
     * Método responsável por validar se a linha esta entre 1 e 9 inclusive
     *
     * @param line linha
     * @return true se estiver, false caso contrário
     */
    private boolean validateLine(char line) {
        return (line >= '1' && line <= '9');
    }

    /**
     * Método responsável por validar se a coluna esta entre 1 e 9 inclusive
     *
     * @param column coluna
     * @return true se estiver, false caso contrário
     */
    private boolean validateColumn(char column) {
        return (column >= 'A' && column <= 'I' || column >= 'a' && column <= 'i');
    }

    /**
     * Método responsável por validar se o caracter recebido é um traço(-)
     *
     * @param trace
     * @return true se for, false caso contrário
     */
    private boolean validateTrace(char trace) {
        return (trace == '-');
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
    private boolean validatePlayText(String play) {
        return (play.length() == 4
                && validateBlock(play.charAt(0))
                && validateTrace(play.charAt(1))
                && validateLine(play.charAt(3))
                && validateColumn(play.charAt(2)));
    }

    /**
     * Método responsável por verificar se ainda é possível jogar com os blocos
     * existentes
     * @return 
     */
    public boolean spaceAvailable() {
        for (int m = 0; m < blocks.size(); m++) {
            if (blocks.get(m) != null) {
                for (int i = 1; i <= 9; i++) {
                    for (int j = 1; j <= 9; j++) {
                        if (validatePlay(blocks.get(m), i, j)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

}
