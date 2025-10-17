package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbPropertyOrder;


@JsonbPropertyOrder({"requestId", "requester", "status", "expired", "passUsed","lockerRequestZone", "lockerRequestId", "startDate", "endDate"})
public class Request implements Comparable<Request> {
    private int requestId;
    private int lockerRequestId;
    private String lockerRequestZone;
    private String passUsed;
    private String requester;
    private String startDate;
    private String endDate;
    private int status;
    private boolean expired;


    public Request( int requestId, int lockerRequestId, String lockerRequestZone, String passUsed, String requester, String startDate, String endDate) {
        this(requestId, lockerRequestId, lockerRequestZone, passUsed, requester, startDate, endDate, 0 , false);
    }


    @JsonbCreator
    public Request(@JsonbProperty("requestId") int requestId,
                   @JsonbProperty("lockerRequestId") int lockerRequestId,
                   @JsonbProperty("lockerRequestZone") String lockerRequestZone,
                   @JsonbProperty("passUsed") String passUsed,
                   @JsonbProperty("requester") String requester,
                   @JsonbProperty("startDate") String startDate,
                   @JsonbProperty("endDate") String endDate,
                   @JsonbProperty("status") int status,
                   @JsonbProperty("expired") boolean expired) {
        this.lockerRequestId = lockerRequestId;
        this.lockerRequestZone = lockerRequestZone;
        this.passUsed = passUsed;
        this.requester = requester;
        this.startDate = startDate;
        this.endDate = endDate;
        this.requestId = requestId;
        this.status = status;
        this.expired =  expired;
    }


    public void setPassUsed(String passUsed) {
        this.passUsed = passUsed;
    }

    public void setStatus(int status) {
        this.status = status;
    }
    public void setExpired(boolean expired) {
        this.expired = expired;
    }


    @JsonbProperty("lockerRequestZone")
    public String getLockerRequestZone() {
        return lockerRequestZone;
    }

    @JsonbProperty("status")
    public int getStatus() {
        return status;
    }

    @JsonbProperty("passUsed")
    public String getPassUsed() {
        return passUsed;
    }

    @JsonbProperty("expired")
    public boolean isExpired() {
        return expired;
    }

    @JsonbProperty("requestId")
    public int getRequestId() {return requestId;}

    @JsonbProperty("lockerRequestId")
    public int getLockerRequestId() {return lockerRequestId;}

    @JsonbProperty("requester")
    public String getRequester() {return requester;}

    @JsonbProperty("startDate")
    public String getStartDate() {return startDate;}

    @JsonbProperty("endDate")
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
