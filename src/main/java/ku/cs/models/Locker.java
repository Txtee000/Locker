package ku.cs.models;
import jakarta.json.bind.annotation.*;

import java.io.Serializable;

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
@JsonbTypeInfo(key = "type", value ={
        @JsonbSubtype(alias = "ManualLocker", type= ManualLocker.class),
        @JsonbSubtype(alias = "Locker", type= Locker.class)
})
public class Locker implements Comparable<Locker>{
    protected int id;
    protected int status;
    protected int size;
    protected String typeLocker;
    protected String startDate;
    protected String endDate;
    protected String requester;
    protected String passKey;
    protected boolean inRequest;
    protected String itemsPicturePath;


    @JsonbCreator
    public Locker(@JsonbProperty("id") int id,
                  @JsonbProperty("size") int size,
                  @JsonbProperty("typeLocker") String typeLocker,
                  @JsonbProperty("passKey") String passKey,
                  @JsonbProperty("inRequest") boolean inRequest,
                  @JsonbProperty("itemsPicturePath") String itemsPicturePath){
        this.id = id;
        this.status = 0;
        this.size = size;
        this.typeLocker = typeLocker;
        this.startDate = "";
        this.endDate = "";
        this.requester = "";
        this.passKey = passKey;
        this.inRequest = inRequest;
        if(itemsPicturePath == null || itemsPicturePath.isEmpty()){
            this.itemsPicturePath = "/images/defaultImageLocker.png";
        }else{
            this.itemsPicturePath = itemsPicturePath;
        }

    }
    public Locker(int id, int size, String typeLocker, String passKey) {
        this(id, size, typeLocker,passKey,false,"");
    }
    public Locker(int id, int size, String typeLocker) {
        this(id, size, typeLocker, "",false,"");
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setTypeLocker(String typeLocker) {
        this.typeLocker = typeLocker;
    }
    public void changeItemsPicturePath(String itemsPicturePath) {
        this.itemsPicturePath = itemsPicturePath;
    }

    public void clearLocker() {
        this.status = 0;
        this.requester = "";
        this.inRequest = false;
        this.startDate = "";
        this.endDate = "";
        this.itemsPicturePath = "/images/defaultImageLocker.png";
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
    public String getItemsPicturePath(){return itemsPicturePath;}

    @Override
    public int compareTo(Locker o) {
        return this.getId() - o.getId();
    }
}
