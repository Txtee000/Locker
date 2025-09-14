package ku.cs.models;
import jakarta.json.bind.annotation.JsonbPropertyOrder;

@JsonbPropertyOrder({
        "id",
        "status",
        "size",
        "typeLocker",
        "passKey",
        "requester",
        "inRequest",
        "startDate",
        "endDate"
})
public class Locker{
    protected int id;
    protected int status;
    protected int size;
    protected String typeLocker;
    protected String startDate;
    protected String endDate;
    protected String requester;
    protected String passKey;
    protected boolean inRequest;

    public Locker(){}
    public Locker(int id, int size, String typeLocker, String passKey) {
        this.id = id;
        this.status = 0; // 0 ว่าง -1 พัง 1 กำลังใช้
        this.size = size;
        this.typeLocker = typeLocker;
        this.startDate = "00/00/00 00:00";
        this.endDate = "00/00/00 00:00";
        this.requester = "";
        this.passKey = passKey;
    }
    public Locker(int id, int size, String typeLocker) {
        this(id, size, typeLocker, "");
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setTypeLocker(String typeLocker) {
        this.typeLocker = typeLocker;
    }

    public void setRequester(String requester){
        this.requester = requester;
    }
    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }
    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }
    public void setPassKey(String passKey) {
        this.passKey = passKey;
    }
    public void setStatus(int status){
        this.status = status;
    }
    public void setSize(int size){
        this.size = size;
    }
    public void setInRequest(boolean inRequest){this.inRequest = inRequest;}
    public int getSize(){
        return size;
    }
    public String getPassKey(){return passKey;}
    public int getId(){
        return id;
    }
    public int getStatus(){
        return status;
    }
    public String getStartDate(){return startDate;}
    public String getEndDate(){return endDate;}
    public String getRequester(){return requester;}
    public String getTypeLocker(){return typeLocker;}
    public boolean isInRequest() {
        return inRequest;
    }
}
