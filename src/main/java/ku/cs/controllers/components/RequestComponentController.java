package ku.cs.controllers.components;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ku.cs.models.Request;
import ku.cs.services.FXComponent;

public class RequestComponentController implements FXComponent.ComponentController {
        @FXML private Label endDateLabel;
        @FXML private Label lockerIDLabel;
        @FXML private Label startDateLabel;
        @FXML private Label statusLabel;
        @FXML private Label zoneNameLabel;
        @FXML private Label startTimeLabel;
        @FXML private Label endTimeLabel;

    @Override
    public void receiveData(Object data) {
        if(data instanceof Request request){
            String[] startDateString = request.getStartDate().split(" ");
            String[] endDateString = request.getEndDate().split(" ");

            zoneNameLabel.setText(request.getLockerRequestZone());
            lockerIDLabel.setText(String.valueOf(request.getLockerRequestId()));

            startDateLabel.setText(startDateString[0]);
            startTimeLabel.setText(startDateString[1]);

            endDateLabel.setText(endDateString[0]);
            endTimeLabel.setText(endDateString[1]);

            if(!request.isExpired()) {
                if (request.getStatus() == 1) {
                    statusLabel.setText("Approved");
                    statusLabel.setStyle("-fx-text-fill: green;");
                } else if (request.getStatus() == 0) {
                    statusLabel.setText("Pending");
                    statusLabel.setStyle("-fx-text-fill: blue;");
                } else {
                    statusLabel.setText("Rejected");
                    statusLabel.setStyle("-fx-text-fill: red;");
                }
            }
            else{
               statusLabel.setText("Expired");
               statusLabel.setStyle("-fx-text-fill: grey;");
            }
        }
    }

}
