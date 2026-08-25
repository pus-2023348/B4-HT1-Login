/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.pablous.system.controller;

import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import java.net.URL;
import java.util.ResourceBundle;
import org.pablous.system.utils.ViewFactory;
import javafx.scene.input.MouseEvent;

/**
 *
 * @author informatica
 */
public class RegisterUserController implements Initializable {

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }
    
      @FXML
    public void onCancel(MouseEvent event){
        ViewFactory viewFacto = new ViewFactory();
        viewFacto.viewLogin();
    }
    
    @FXML
    public void onCreateUser(MouseEvent event){        
        
        
        
    }

}
