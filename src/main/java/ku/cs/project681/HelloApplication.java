package ku.cs.project681;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        configRoutes();
        FXRouter.bind(this, stage, "Project 2568/1");
        FXRouter.goTo("login-staff");
    }

    private void configRoutes() {
        String viewPath = "ku/cs/views/";
        FXRouter.when("login-staff", viewPath + "login-staff.fxml", 1280, 720);
        FXRouter.when("staff-manage-locker", viewPath + "staff-manage-locker.fxml", 1280, 720);
        FXRouter.when("staff-manage-key", viewPath + "staff-manage-key.fxml", 1280, 720);
        FXRouter.when("staff-service-locker", viewPath + "staff-service-locker.fxml", 1280, 720);


    }

    public static void main(String[] args) {
        launch();
    }
}