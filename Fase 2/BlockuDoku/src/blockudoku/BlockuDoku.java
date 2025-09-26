/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package blockudoku;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author João
 */
public class BlockuDoku extends Application {
    
    @Override
    public void start(Stage primaryStage) {
              
        MainMenu menu = new MainMenu();
              
        
        Scene scene = new Scene(menu, 400, 500);
        
        primaryStage.setTitle("Blocu Doku");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
