package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbPropertyOrder;

@JsonbPropertyOrder({
        "TYPEKEY",
        "passKey",
        "available"
})

public class Key implements Comparable<Key> {
    private final String TYPEKEY;
    private boolean available;
    private String passKey;
    private int lockerId;
    public Key(String typeKey,String passKey){
        this(typeKey,passKey,true,0);
    }

    @JsonbCreator
    public Key(@JsonbProperty("TYPEKEY") String typeKey,
                            @JsonbProperty("passKey") String passKey,
                            @JsonbProperty("available") boolean available,
                            @JsonbProperty("lockerId") int lockerId)
                          {
        this.TYPEKEY = typeKey;
        this.passKey = passKey;
        this.available = available;
        this.lockerId = lockerId;
    }
    public void setPassKey(String passKey) {
        this.passKey = passKey;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    public void setLockerId(int lockerId) {
        this.lockerId = lockerId;
    }
    public String getPassKey() {
        return passKey;
    }

    public boolean isAvailable() {
        return available;
    }

    public String getTYPEKEY() {
        return TYPEKEY;
    }
    public int getLockerId() {return lockerId;}
    @Override
    public int compareTo(Key o) {
        int thisKey = Integer.parseInt(this.passKey);
        int otherKey = Integer.parseInt(o.passKey);
        return Integer.compare(thisKey, otherKey);
    }
}
