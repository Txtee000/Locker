package ku.cs.project681;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXRouter.bind(this, stage, "LockerLockJai", 1280, 720);
        stage.getIcons().add(new Image(getClass().getResource("/images/logo.png").toExternalForm()));
        configRoutes();
        registerComponents();
        FXRouter.goTo("login");
    }

    private void configRoutes() {
        String viewPath = "ku/cs/views/";
        FXRouter.when("login", viewPath + "login.fxml");
        FXRouter.when("register", viewPath + "register.fxml");
        FXRouter.when("login-staff", viewPath + "login-staff.fxml");
        FXRouter.when("staff-manage-locker", viewPath + "staff-manage-locker.fxml");
        FXRouter.when("main-user-zone", viewPath + "main-user-select-zone.fxml");
        FXRouter.when("main-admin-manage-accounts", viewPath + "main-admin-manage-accounts.fxml");
        FXRouter.when("main-admin-manage-zone", viewPath + "main-admin-manage-zone.fxml");
        FXRouter.when("main-admin-manage-staff", viewPath + "main-admin-manage-staff.fxml");
        FXRouter.when("admin-add-staff", viewPath + "admin-add-staff.fxml");
        FXRouter.when("admin-edit-staff", viewPath + "admin-edit-staff.fxml");
        FXRouter.when("main-staff-manage-locker", viewPath + "main-staff-manage-locker.fxml");
        FXRouter.when("main-staff-manage-key", viewPath + "main-staff-manage-key.fxml");
        FXRouter.when("main-staff-service-locker", viewPath + "main-staff-service-locker.fxml");
        FXRouter.when("main-staff-service-locker-history", viewPath + "main-staff-service-locker-history.fxml");
        FXRouter.when("main-staff-service-locker-request", viewPath + "main-staff-service-locker-request.fxml");
        FXRouter.when("staff-add-locker", viewPath + "staff-add-locker.fxml");
        FXRouter.when("staff-add-key", viewPath + "staff-add-key.fxml");
        FXRouter.when("main-user-info-locker", viewPath + "main-user-info-locker.fxml");
        FXRouter.when("credit", viewPath + "credit.fxml");
        FXRouter.when("settings", viewPath + "settings.fxml");
        FXRouter.when("debug-add-zone", viewPath + "debug-add-zone.fxml");
        FXRouter.when("main-user-view-request", viewPath + "main-user-view-request.fxml");
        FXRouter.when("user-request-locker", viewPath + "user-request-locker.fxml");
        FXRouter.when("manage-locker-info", viewPath + "manage-locker-info.fxml");
        FXRouter.when("view-locker-detail", viewPath + "view-locker-detail.fxml");
    }


    private static void registerComponents() {
        String componentPath = "ku/cs/components/";
        FXComponent.register("account-component", componentPath + "account-component.fxml");
        FXComponent.register("locker-component", componentPath + "locker-component.fxml");
        FXComponent.register("staff-locker-component", componentPath + "staff-manage-locker-component.fxml");
        FXComponent.register("staff-key-component", componentPath + "staff-manage-key-component.fxml");
        FXComponent.register("staff-service-locker-component", componentPath + "staff-service-locker-component.fxml");
        FXComponent.register("staff-service-requester-component", componentPath + "staff-service-requester-component.fxml");
        FXComponent.register("staff-service-request-key-component", componentPath + "staff-service-request-key-component.fxml");
        FXComponent.register("staff-service-locker-history-component", componentPath + "staff-service-locker-history-component.fxml");
        FXComponent.register("staff-service-usage-history-component", componentPath + "staff-service-usage-history-component.fxml");
        FXComponent.register("request-component", componentPath + "request-component.fxml");
        FXComponent.register("zone-component", componentPath + "zone-component.fxml");
        FXComponent.register("user-own-locker-component", componentPath + "user-own-locker-component.fxml");
        FXComponent.register("zone-mini-component", componentPath + "zone-mini-component.fxml");
        FXComponent.register("staff-component", componentPath + "staff-component.fxml");

    }

    public static void main(String[] args) {
        launch();
    }
}