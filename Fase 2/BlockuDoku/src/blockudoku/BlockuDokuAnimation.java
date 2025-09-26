/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.util.Duration;

/**
 * Classe responsável pela animação do texto "BlockuDOku"
 * @author João
 */
public class BlockuDokuAnimation {
    
    /**
     * Método responsável por criar a animação e reproduzila
     * @param lbl 
     */
    public void setAnimation(Label lbl){
        Timeline timeline = new Timeline();
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.setAutoReverse(true);
        
        KeyValue keyValue1 = new KeyValue(lbl.rotateProperty(),15);
        KeyFrame keyFrame1 = new KeyFrame(Duration.millis(1000), keyValue1);
        
        KeyValue keyValue2 = new KeyValue(lbl.rotateProperty(),-15);
        KeyFrame keyFrame2 = new KeyFrame(Duration.millis(2000), keyValue2);
        
        timeline.getKeyFrames().addAll(keyFrame1, keyFrame2);
        timeline.play();
    }
}
