package ku.cs.models;

public class Request implements Comparable<Request> {
    private int requestId;
    private int lockerRequestId;
    private String lockerRequestZone;
    private String passUsed;
    private String requester;
    private String startDate;
    private String endDate;
    private int status; //0=รอ 1=อนุมัติ -1= ไม่อนุมัติ
    private boolean expired;
    public Request() {}
    public Request(int requestId, int lockerRequestId, String lockerRequestZone, String passUsed, String requester, String startDate, String endDate) {
        this.lockerRequestId = lockerRequestId;
        this.lockerRequestZone = lockerRequestZone;
        this.passUsed = passUsed;
        this.requester = requester;
        this.startDate = startDate;
        this.endDate = endDate;
        this.requestId = requestId;
        this.status = 0;
        this.expired =  false;
    }



    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public void setLockerRequestId(int lockerRequestId) {
        this.lockerRequestId = lockerRequestId;
    }
    public void setPassUsed(String passUsed) {
        this.passUsed = passUsed;
    }
    public void setLockerRequestZone(String lockerRequestZone) {
        this.lockerRequestZone = lockerRequestZone;
    }

    public void setRequester(String requester) {
        this.requester = requester;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }


    public String getLockerRequestZone() {
        return lockerRequestZone;
    }

    public int getStatus() {
        return status;
    }
    public String getPassUsed() {
        return passUsed;
    }
    public void setStatus(int status) {
        this.status = status;
    }
    public boolean isExpired() {
        return expired;
    }
    public void setExpired(boolean expired) {
        this.expired = expired;
    }
    public int getRequestId() {return requestId;}
    public int getLockerRequestId() {return lockerRequestId;}
    public String getRequester() {return requester;}
    public String getStartDate() {return startDate;}
    public String getEndDate() {return endDate;}
    @Override
    public int compareTo(Request o) {
        if(this.requestId < o.requestId){
            return 1;
        }
        else if(this.requestId > o.requestId){
            return -1;
        }
        return 0;
    }
}
