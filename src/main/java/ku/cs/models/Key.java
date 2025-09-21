package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbPropertyOrder;

@JsonbPropertyOrder({
        "TYPEKEY",
        "passKey",
        "avaliable"
})

public class Key implements Comparable<Key> {
    private final String TYPEKEY;
    private boolean avaliable;
    private String passKey;
    private String lockerId;
    public Key(String typeKey,String passKey){
        this(typeKey,passKey,true,"");
    }

    @JsonbCreator
    public Key(@JsonbProperty("TYPEKEY") String typeKey,
                            @JsonbProperty("passKey") String passKey,
                            @JsonbProperty("avaliable") boolean avaliable,
                            @JsonbProperty("lockerId") String lockerId)
                          {
        this.TYPEKEY = typeKey;
        this.passKey = passKey;
        this.avaliable = avaliable;
        this.lockerId = lockerId;
    }
    public void setPassKey(String passKey) {
        this.passKey = passKey;
    }
    public void setAvaliable(boolean avaliable) {
        this.avaliable = avaliable;
    }
    public void setLockerId(String lockerId) {
        this.lockerId = lockerId;
    }
    public String getPassKey() {
        return passKey;
    }

    public boolean isAvaliable() {
        return avaliable;
    }

    public String getTYPEKEY() {
        return TYPEKEY;
    }
    public String getLockerId() {return lockerId;}
    @Override
    public int compareTo(Key o) {
        int thisKey = Integer.parseInt(this.passKey);
        int otherKey = Integer.parseInt(o.passKey);
        return Integer.compare(thisKey, otherKey);
    }
}
