/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.pablous.system.utils;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URL;
import javafx.fxml.FXMLLoader;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.Scene;
import org.pablous.system.ClasePrincipal;

/**
 *
 * @author informatica
 */
public class ViewFactory {
    
    private final String PATH_VIEWS = "/org/pablous/system/view/";
    
    public Scene loadFileFXML(String nameFXML, int width, int height) {
        String pathOffile = PATH_VIEWS + nameFXML;
        try {
            //Fxmlloader
            FXMLLoader loaderFXML = new FXMLLoader();
            //leer la url del archivo
            //llamar al archivo 
            URL urlFile = ClasePrincipal.class.getResource(pathOffile);
            loaderFXML.setBuilderFactory(new JavaFXBuilderFactory());
            loaderFXML.setLocation(urlFile);
            return new Scene(loaderFXML.load(), width, height);
            
        } catch (IOException e) {
            throw new UncheckedIOException(e);
            
        }
    }
    
    public void loadSCene(String nameFXML) {
        Scene scene = null;
        try {
            switch (nameFXML) {
                case "login" -> {
                    SceneManager.getInstanciaSceneManager().getStagePrincipal().setTitle("LOGIN USUARIOS");
                    SceneManager.getInstanciaSceneManager().getStagePrincipal().setResizable(false);
                    scene = loadFileFXML("LoginView.fxml", 300, 400);
                }
                default ->
                    scene = loadFileFXML("LoginView.fxml", 300, 400);
                
            }
            SceneManager.getInstanciaSceneManager().changeScene(scene);
        } catch (NullPointerException objetoNulo) {
            //Alert
            System.out.println("error load scene");
        }
    }
    
    public void viewLogin() {
        loadSCene("login");
    }
    
}
