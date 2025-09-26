/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import java.io.Serializable;
import javafx.scene.control.Alert;

/**
 * Classe responsável por criar um diálogo de alerta
 * @author João e Miguel
 */
public class DialogAlert extends Alert implements Serializable{
    
    public DialogAlert(AlertType alertType, String title,String headerText, String contentText) {
        super(alertType);
        this.setTitle(title);
        this.setHeaderText(headerText);
        this.setContentText(contentText);
    }
    
}
