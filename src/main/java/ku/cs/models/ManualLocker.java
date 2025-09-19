package ku.cs.models;
import jakarta.json.Json;
import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbPropertyOrder;
@JsonbPropertyOrder({
        "id",
        "status",
        "size",
        "typeLocker",
        "passKey",
        "typeKey",
        "requester",
        "itemsPicturePath",
        "inRequest",
        "startDate",
        "endDate"
})
public class ManualLocker extends Locker {
    private String typeKey;

    @JsonbCreator
    public ManualLocker(@JsonbProperty("id") int id,
                        @JsonbProperty("size") int size,
                        @JsonbProperty("typeLocker") String typeLocker,
                        @JsonbProperty("passKey") String passKey,
                        @JsonbProperty("typeKey") String typeKey,
                        @JsonbProperty("inRequest") boolean inRequest,
                        @JsonbProperty("itemsPicturePath") String itemsPicturePath) {
        super(id, size, typeLocker, passKey, inRequest,"");
        this.typeKey = typeKey;
    }



    public ManualLocker(int id, int size, String typeLocker,String typeKey) {
        super(id,size, typeLocker);
        this.typeKey = typeKey;
    }

    // รับกุญเเจจากตอน request/
    public void setKey(String typeKey, String passKey){
        this.typeKey = typeKey;
        this.passKey = passKey;
    }
    public void setTypeKey(String typeKey) {
        this.typeKey = typeKey;
    }
    public String getTypeKey(){
        return typeKey;
    }
}
