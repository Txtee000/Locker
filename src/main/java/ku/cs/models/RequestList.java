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
        requestList.add(new Request(lockerRequestId, lockerRequestZone, requester, startDate, endDate));
    }

    public void acceptRequest(int lockerReqestId, String typeKey, String passKey) { // for manual locker
        Request target = null;
        for (Request request : requestList) {
            if (request.getLockerRequestId() == lockerReqestId) {
                target = request;
            }
        }

        // make this allow requester to access their locker.

        if (target != null) {requestList.remove(target);}
    }

    public void acceptRequest(int lockerReqestId, String passKey) { // for digital locker
        Request target = null;
        for (Request request : requestList) {
            if (request.getLockerRequestId() == lockerReqestId) {
                target = request;
            }
        }

        // make this allow requester to access their locker.

        if (target != null) {requestList.remove(target);}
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
