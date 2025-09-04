package ku.cs.project681;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        configRoutes();
        registerComponents();
        FXRouter.bind(this, stage, "Project 2568/1");
        FXRouter.goTo("login");
    }

    private void configRoutes() {
        String viewPath = "ku/cs/views/";
        FXRouter.when("login", viewPath + "login.fxml",1280, 720);
        FXRouter.when("register", viewPath + "register.fxml",1280,720 );
        FXRouter.when("login-staff", viewPath + "login-staff.fxml", 1280, 720);
        FXRouter.when("staff-manage-locker", viewPath + "staff-manage-locker.fxml", 1280, 720);
        FXRouter.when("main-user-zone", viewPath + "main-user-select-zone.fxml", 1280, 720);
        FXRouter.when("main-admin-manage-user", viewPath + "main-admin-manage-user.fxml", 1280, 720);
        FXRouter.when("main-admin-manage-zone", viewPath + "main-admin-manage-zone.fxml", 1280, 720);
        FXRouter.when("main-admin-manage-staff", viewPath + "main-admin-manage-staff.fxml", 1280, 720);
        FXRouter.when("admin-add-zone", viewPath + "admin-add-zone.fxml", 1280, 720);
        FXRouter.when("admin-add-staff", viewPath + "admin-add-staff.fxml", 1280, 720);
        FXRouter.when("main-staff-manage-locker", viewPath + "main-staff-manage-locker.fxml", 1280, 720);
        FXRouter.when("main-staff-manage-key", viewPath + "main-staff-manage-key.fxml", 1280, 720);
        FXRouter.when("main-staff-service-locker", viewPath + "main-staff-service-locker.fxml", 1280, 720);
        FXRouter.when("main-staff-service-locker-history", viewPath + "main-staff-service-locker-history.fxml", 1280, 720);
        FXRouter.when("main-staff-service-locker-request", viewPath + "main-staff-service-locker-request.fxml", 1280, 720);
        FXRouter.when("staff-add-locker", viewPath + "staff-add-locker.fxml", 1280, 720);
        FXRouter.when("staff-add-key", viewPath + "staff-add-key.fxml", 1280, 720);
        FXRouter.when("main-user-info-locker", viewPath + "main-user-info-locker.fxml", 1280, 720);
        FXRouter.when("credit", viewPath + "credit.fxml", 1280, 720);
        FXRouter.when("settings", viewPath + "settings.fxml", 1280, 720);
        FXRouter.when("change-password", viewPath + "change-password.fxml", 1280, 720);
        FXRouter.when("debug", viewPath + "debug.fxml", 1280, 720);
        FXRouter.when("debug-add-zone", viewPath + "debug-add-zone.fxml", 1280, 720);

        FXRouter.when("user-request-locker", viewPath + "user-request-locker.fxml", 1280, 720);
    }


    private static void registerComponents() {
        String componentPath = "ku/cs/components/";
        FXComponent.register("account-component", componentPath + "account-component.fxml");
    }

    public static void main(String[] args) {
        launch();
    }
}