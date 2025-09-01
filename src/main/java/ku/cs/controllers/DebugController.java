package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import ku.cs.models.Authentication;
import ku.cs.models.AuthenticationList;
import ku.cs.services.AuthenticationListFileDatasource;
import ku.cs.services.Datasource;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class DebugController {
    @FXML private ListView<Authentication> authenticationListView;
    @FXML private TextField usernameAuthField;
    @FXML private TextField passwordAuthField;
    @FXML private TextField roleAuthField;

    private AuthenticationList authentications;
    private AuthenticationListFileDatasource datasource;

    @FXML
    public void initialize() {
        datasource = new AuthenticationListFileDatasource("authentication.csv");
        authentications = datasource.readData();
        showAuthentication(authentications);
    }

    protected void showAuthentication(AuthenticationList authentication) {
        authenticationListView.getItems().clear();
        authenticationListView.getItems().addAll(authentication.getAuthenticationList());
    }

    @FXML
    protected void onAddAuth() {
        authentications.addAuthentication(usernameAuthField.getText(), passwordAuthField.getText(), roleAuthField.getText());
        usernameAuthField.clear();
        passwordAuthField.clear();
        roleAuthField.clear();
        datasource.writeData(authentications);
        showAuthentication(authentications);
    }

    @FXML
    protected void onBack() {
        try {
            FXRouter.goTo("login");
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }
}
