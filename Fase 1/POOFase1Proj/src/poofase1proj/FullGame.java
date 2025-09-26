package poofase1proj;

import java.util.ArrayList;

/**
 *
 * @author João e Miguel
 */
public class FullGame {

    InputReader reader;
    private Player player;
    private Game game;
    private TopScores topScores;
    private SelfScores selfScores;
    private GameSavingFileHandler gameSavingFile;
    private TopScoresFileHandler topScoresFile;
    private SelfScoresFileHandler selfScoresFile;

    /**
     * COnstrutor para objetos da classe FullGame
     */
    public FullGame() {
        reader = new InputReader();
        String name = reader.getText("Insire o seu nome");
        player = new Player(name);
        topScoresFile = new TopScoresFileHandler();
        selfScoresFile = new SelfScoresFileHandler(name);
        gameSavingFile = new GameSavingFileHandler(name);
        

        

        play();
    }

    /**
     * Método responsável por finalizar o programa
     */
    public void quit() {
        System.out.println("\n\nThanks for playing BlockuDoku, bye!");
        System.exit(0);
    }

    /**
     * Método responsável por mostrar o menu inicial
     */
    private void play() {
        char c;
        boolean repeat = false;
        do {
            System.out.println("Olá " + player.getName());
            System.out.print("\n1 - Iniciar novo jogo");
            System.out.print("\n2 - Abrir jogo");
            System.out.print("\n3 - Mostrat pontuações pessoais");
            System.out.print("\n4 - Ranking (TOP 10)");
            System.out.print("\n0 - Sair\n\n");
            c = reader.getChar("> Insira um número: ");
            switch (c) {
                case '0':
                    String str = reader.getText("\nTem a certeza que quer sair?(sim/nao)");
                    if (answerValidation(str)) {
                        if (str.equalsIgnoreCase("Sim")) {
                            repeat = false;
                            quit();
                        }
                    } else {
                        System.out.println("\nInsira uma resposta válida");
                        repeat = true;
                    }
                    break;
                case '1':
                    secondMenu();
                    break;
                case '2':
                    game = gameSavingFile.showGame();
                    if (game != null) {
                        game.play();
                    }
                    break;
                case '3':
                    showSelfScores();
                    break;
                case '4':
                    showTopScores();
                    break;
                default:
                    repeat = true;
            }
        } while (repeat = true);
    }

    /**
     * Método responsável por mostrar o menu onde o utilizador poderá escolher a
     * dificuldade com que quer jogar (básica ou avançada). Caso escolher uma delas,
     * então, o jogo irá dar início
     */
    private void secondMenu() {
        char c;
        System.out.println("\n1 - Iniciar novo jogo - modo básico");
        System.out.println("2 - Iniciar novo jogo - modo avançado");
        System.out.println("0 - Voltar");

        do {
            c = reader.getChar("\n> Insira um número: ");
        } while (c != '0' && c != '1' && c != '2');
        switch (c) {
            case '0':
                play();
                break;
            case '1':
                game = new Game(false, player.getName());
                game.play();
                break;
            default:
                game = new Game(true, player.getName());
                game.play();
                break;
        }
        play();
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
     * Método responsável por mostrar as melhores 10 pontuações
     */
    public void showTopScores() {
        if (topScoresFile.getTopScores() != null) {
            topScores = new TopScores(topScoresFile.getTopScores().getTopScores());
        } else {
            topScores = new TopScores();
        }
        
        ArrayList<ScoreInfo> topScoresArr = topScores.getTopScores();
        System.out.println("\nTop 10 Pontuações\n");
        if (!topScoresArr.isEmpty()) {
            for (ScoreInfo scoreInfo : topScoresArr) {
                System.out.println(scoreInfo.asTopScore());
            }
        } else {
            System.out.println("\nNão existe ainda nenhuma pontuação\n");
        }
        System.out.println("\n");

    }

    /**
     * Método responsável por mostrar todas as pontuações do jogador que está
     * a usar a aplicação neste momento.
     */
    public void showSelfScores() {
        if (selfScoresFile.getSelfScores() != null) {
            selfScores = new SelfScores(selfScoresFile.getSelfScores().getSelfScores());
        } else {
            selfScores = new SelfScores();
        }
        ArrayList<ScoreInfo> selfScoresArr = selfScores.getSelfScores();
        System.out.println("\npontuações Pessoais");
        if (!selfScoresArr.isEmpty()) {
            for (ScoreInfo scoreInfo : selfScoresArr) {
                System.out.println(scoreInfo.asPersonalScore());
            }
        } else {
            System.out.println("\nNão existe nenhuma pontuação para o nome " + player.getName() + "\n");
        }
        System.out.println("\n");

    }
}
