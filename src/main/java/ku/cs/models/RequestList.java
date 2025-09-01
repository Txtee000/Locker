package ku.cs.models;

import java.util.ArrayList;

public class RequestList {
    private ArrayList<Request> requestList;

    public RequestList() {
        requestList = new ArrayList();
    }

    public void addRequest(int lockerRequestId, String lockerRequestZone, String requester, String startDate, String endDate) {
        requestList.add(new Request(lockerRequestId, lockerRequestZone, requester, startDate, endDate));
    }

    public void acceptRequest(int lockerReqestId) {
        Request target = null;
        for (Request request : requestList) {
            if (request.getLockerRequestId() == lockerReqestId) {
                target = request;
            }
        }
        // make this allow requester to access locker
        if (target != null) {requestList.remove(target);}
    }

    public ArrayList<Request> getRequestList() {return requestList;}
}
