package ku.cs.models;

public class ManualLocker extends Locker {
    private String typeKey;
    public ManualLocker(int id, int size, String typeLocker){
        super(id,size, typeLocker);
    }
    // รับกุญเเจจากตอน request/
    public void setKey(String typeKey, String passKey){
        this.typeKey = typeKey;
        this.passKey = passKey;
    }
    public String getKey(){
        return this.typeKey;
    }
}
