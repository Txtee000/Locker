package ku.cs.models;

import java.util.ArrayList;

public class RequestList {
    private ArrayList<Request> requestList;

    public RequestList() {
        requestList = new ArrayList<>();
    }
    public void setNewList(ArrayList<Request> requestList ) {
        this.requestList = requestList;
    }
    public void addRequest(int lockerRequestId, String lockerRequestZone, String requester, String startDate, String endDate) {
        requestList.add(new Request(lockerRequestId, lockerRequestZone, "", requester, startDate, endDate));
    }

    public Request findRequest(int lockerReqestId) {
        for (Request request : requestList) {
            if (request.getLockerRequestId() == lockerReqestId) {
                return request;
            }
        }
        return null;
    }

    public ArrayList<Request> getRequestList() {return requestList;}
}
