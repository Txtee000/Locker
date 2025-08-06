package ku.cs.controllers;

import javafx.fxml.FXML;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class CreditController {

    @FXML
    protected void onBackLoginButton(){
        try {
            FXRouter.goTo("login");
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }
}
