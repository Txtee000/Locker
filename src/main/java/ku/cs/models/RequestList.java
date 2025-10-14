package ku.cs.models;

import java.util.ArrayList;

public class RequestList {
    private ArrayList<Request> requestList;
    private int requestIdCount = 0;


    public RequestList() {
        requestList = new ArrayList<>();
    }
    public void setNewList(ArrayList<Request> requestList ) {
        this.requestList = requestList;
    }
    public void resyncIdCounterFromData() {
        int max = 0;
        for (Request r : requestList) {
            if (max < r.getRequestId()) {
                max = r.getRequestId();
            }
        }
        this.requestIdCount = max;
    }

    public void addRequest(int lockerRequestId, String lockerRequestZone, String requester, String startDate, String endDate) {
        resyncIdCounterFromData();
        requestIdCount++;
        requestList.add(new Request(requestIdCount, lockerRequestId, lockerRequestZone, "", requester, startDate, endDate));
    }

    public Request findRequestByRequestId(int requestId) {
        for (Request request : requestList) {
            if (request.getRequestId() == requestId) {
                return request;
            }
        }
        return null;
    }
    public Request findRequestByLockerId(int lockerRequestId) {
        for (Request request : requestList) {
            if (request.getLockerRequestId() == lockerRequestId) {
                return request;
            }
        }
        return null;
    }

    public void rejectAllPendingRequests(String zoneName) {
        for (Request request : requestList) {
            if (request.getLockerRequestZone().equals(zoneName) && request.getStatus() == 0 && !request.isExpired()) {
                request.setStatus(-1);
            }
        }
    }

    public ArrayList<Request> filterRequestStatus(ArrayList<Request> requests,int status) {
        ArrayList<Request> filteredRequests = new ArrayList<>();
        if(status == -2){
            for (Request request : requests) {
                if(request.isExpired()){
                    filteredRequests.add(request);
                }
            }
        }
        else {
            for (Request request : requests) {
                if (!request.isExpired() && request.getStatus() == status) {
                    filteredRequests.add(request);
                }
            }
        }
        return filteredRequests;
    }


    public ArrayList<Request> getRequestList() {return requestList;}
}
