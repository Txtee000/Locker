package ku.cs.models;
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
        "inRequest",
        "startDate",
        "endDate"
})
public class ManualLocker extends Locker {
    @JsonbProperty("typeKey")
    private String typeKey;
    public ManualLocker(int id, int size, String typeLocker){
        super(id,size, typeLocker);
        this.typeKey = "";
    }
    // รับกุญเเจจากตอน request/
    public void setKey(String typeKey, String passKey){
        this.typeKey = typeKey;
        this.passKey = passKey;
    }
    public String getTypeKey(){
        return typeKey;
    }
}
