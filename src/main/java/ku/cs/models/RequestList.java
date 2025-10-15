package ku.cs.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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

    public ArrayList<Request> filterRequester(String username) {
        ArrayList<Request> requests = new ArrayList<>();
        if (username == null) return requests;
        for(Request request : requestList){
            if(request.getRequester()!=null && request.getRequester().equals(username)){
                requests.add(request);
            }
        }
        return requests;
    }

    public boolean expireOverdueRequests(LockerZoneList lockerZoneList) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime now = LocalDateTime.now();
        boolean overdue = false;
        for(Request request : requestList){
            if(!request.isExpired()){
                String endDate = request.getEndDate();
                if(endDate != null){
                    LocalDateTime endDateTime = LocalDateTime.parse(endDate, formatter);
                    if(now.isAfter(endDateTime)){
                        request.setExpired(true);
                        LockerZone zone = lockerZoneList.findZoneByName(request.getLockerRequestZone());
                        Locker locker = zone.findLockerById(request.getLockerRequestId());
                        locker.clearLocker();
                        overdue = true;
                    }
                }
            }
        }
        return overdue;
    }

    public ArrayList<Request> getRequestList() {return requestList;}
}
