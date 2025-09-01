package ku.cs.models;

public class Request {
    private static int requestIdCount = 0;
    private int requestId;
    private int lockerRequestId;
    private String lockerRequestZone;
    private String requester;
    private String startDate;
    private String endDate;

    public Request(int lockerRequestId, String lockerRequestZone, String requester, String startDate, String endDate) {
        this.lockerRequestId = lockerRequestId;
        this.lockerRequestZone = lockerRequestZone;
        this.requester = requester;
        this.startDate = startDate;
        this.endDate = endDate;
        this.requestId = ++requestIdCount;
    }

    public int getRequestId() {return requestId;}
    public int getLockerRequestId() {return lockerRequestId;}
    public String getRequester() {return requester;}
    public String getStartDate() {return startDate;}
    public String getEndDate() {return endDate;}
}
