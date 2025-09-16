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
    @FXML private Label typekeyLabel;
    @FXML private Label sizeLockerLabel;
    private Locker locker;
    private ManualLocker manualLocker;

    @Override
    public void receiveData(Object data){
        if(data instanceof Locker l){
            locker = l;
            if(l instanceof ManualLocker){
                manualLocker = (ManualLocker) l;
            }else{
                manualLocker = null;
            }

        }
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
        if(locker != null){
            idLabel.setText(String.valueOf(locker.getId()));
            typeLockerLabel.setText(String.valueOf(locker.getTypeLocker()));
            sizeLockerLabel.setText(String.valueOf(locker.getSize()));
            if (locker instanceof ManualLocker manualLocker) {
                typekeyLabel.setText(manualLocker.getKey());
            }
            else{
                typekeyLabel.setText("Digital key");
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
