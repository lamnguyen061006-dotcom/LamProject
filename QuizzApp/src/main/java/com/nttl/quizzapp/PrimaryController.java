package com.nttl.quizzapp;

import com.nttl.utils.MyAlert;
import com.nttl.utils.themes.themetypes;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;

public class PrimaryController implements Initializable{

        @Override
    public void initialize(URL url, ResourceBundle rb) {

    }
    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
    
    @FXML private ComboBox<themetypes> cbThemes;
    
    
    public void manageQ(ActionEvent e){
//        Alert alert=new Alert(Alert.AlertType.INFORMATION);
//        alert.setTitle("quizz app");
//        alert.setContentText("comming soon~~~");
//        alert.show();
MyAlert.getInstance().showAlert("comming soon~~~");
    }
    public void practice(ActionEvent e){
        
    }
    public void exam(ActionEvent e){
        
    }


            
}
