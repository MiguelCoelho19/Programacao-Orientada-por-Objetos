/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

/**
 * Classe responsável por simular um jogador
 * @author João e Miguel
 */
public class Player {
    private String name;

    public Player(String name) {
        if (name == null || name.isEmpty()) {
            this.name = "desconhecido";
        } else {
            this.name = name;
        }
    }

    /**
     * Método seletor do nome do jogador
     * @return name
     */
    public String getName() {
        return name;
    }
}
