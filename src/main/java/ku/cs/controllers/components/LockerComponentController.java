package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.models.Locker;
import ku.cs.models.ManualLocker;
import ku.cs.services.FXComponent;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class LockerComponentController implements FXComponent.ComponentController {
    @FXML private Label idLabel;
    @FXML private Label typeLockerLabel;
    @FXML private Label typeKeyLabel;
    @FXML private Label sizeLockerLabel;
    private Locker locker;
    private ManualLocker manualLocker;

    @Override
    public void receiveData(Object data){
        locker = null;
        if(data instanceof ManualLocker){
            manualLocker =  (ManualLocker) data;
            locker = manualLocker;
        }else{
            locker = (Locker) data;
        }
        showLocker();
    }
    private void showLocker(){
        if(locker != null){
            if(manualLocker != null){
                idLabel.setText(String.valueOf(manualLocker.getId()));
                typeLockerLabel.setText(String.valueOf(manualLocker.getTypeLocker()));
                sizeLockerLabel.setText(String.valueOf(manualLocker.getSize()));
                typeKeyLabel.setText(manualLocker.getTypeLocker());
            }
            else{
                idLabel.setText(String.valueOf(locker.getId()));
                typeLockerLabel.setText(String.valueOf(locker.getTypeLocker()));
                sizeLockerLabel.setText(String.valueOf(locker.getSize()));
                typeLockerLabel.setText(locker.getTypeLocker());
            }
        }
    }
    @FXML
    public void onSelectLockerButton(){
        try{
            if(locker.getTypeLocker().equals("Manual")){
                FXRouter.goTo("user-request-locker",manualLocker.getId());
            }
            else{
                FXRouter.goTo("user-request-locker",locker.getId());
            }
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

}
