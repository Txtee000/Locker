package ku.cs.controllers.components;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;
import ku.cs.controllers.MainUserInfoLockerController;
import ku.cs.models.Locker;
import ku.cs.models.LockerZone;
import ku.cs.models.LockerZoneList;
import ku.cs.models.ManualLocker;
import ku.cs.services.Datasource;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;
import ku.cs.services.LockerZoneListFileDatasource;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;

public class UserOwnLockerComponentController implements FXComponent.ComponentController {
    @FXML private Label idLabel;
    @FXML private Label typeLockerLabel;
    @FXML private Label typekeyLabel;
    @FXML private Label sizeLockerLabel;
    private Locker locker;
    private ManualLocker manualLocker;
    private HashMap<String, String> lockerDetails;

    @Override
    public void receiveData(Object data){
        lockerDetails = (HashMap<String, String>) data;
        clearLocker();
        showLocker();
    }

    private void clearLocker(){
        idLabel.setText("");
        typeLockerLabel.setText("");
        typekeyLabel.setText("");
        sizeLockerLabel.setText("");
    }
    private void showLocker(){
        if(lockerDetails != null){
            idLabel.setText(lockerDetails.get("id"));
            typeLockerLabel.setText(lockerDetails.get("typeLocker"));
            sizeLockerLabel.setText(lockerDetails.get("sizeLocker"));
            if (lockerDetails.get("typeLocker").equals("Manual")) {
                typekeyLabel.setText(lockerDetails.get("typeKey"));
            }
            else{
                typekeyLabel.setText("Digital key");
            }
        }
    }
    @FXML
    public void onShowLockerButton(ActionEvent event){
        try {
            if (lockerDetails.get("itemsPicturePath").equals("")) {
                FileChooser chooser = new FileChooser();
                chooser.setInitialDirectory(new File(System.getProperty("user.dir")));
                chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("images PNG JPG", "*.png", "*.jpg", "*.jpeg"));
                Node source = (Node) event.getSource();
                File file = chooser.showOpenDialog(source.getScene().getWindow());
                if (file != null) {
                    try {
                        File destDir = new File("images");
                        if (!destDir.exists()) destDir.mkdirs();
                        String[] fileSplit = file.getName().split("\\.");
                        String filename = LocalDate.now() + "_" + System.currentTimeMillis() + "."
                                + fileSplit[fileSplit.length - 1];
                        Path target = FileSystems.getDefault().getPath(
                                destDir.getAbsolutePath() + System.getProperty("file.separator") + filename
                        );
                        Files.copy(file.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
                        lockerDetails.put("itemsPicturePath", "images" + File.separator + filename);
                        Datasource<LockerZoneList> lockerZoneListDatasource = new LockerZoneListFileDatasource("lockerZone-list.json");
                        LockerZoneList lockerZoneList = lockerZoneListDatasource.readData();
                        LockerZone zone = lockerZoneList.findZoneByName(lockerDetails.get("zone"));
                        for (Locker locker : zone.getLockerList()) {
                            if (locker.getId() == Integer.parseInt(lockerDetails.get("id"))) {
                                locker.changeItemsPicturePath("images" + File.separator + filename);
                                break;
                            }
                        }
                        lockerZoneListDatasource.writeData(lockerZoneList);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
            FXRouter.goTo("view-locker-detail",lockerDetails);
        }catch (Exception e){
            e.printStackTrace();
        }
    }



}
