package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbPropertyOrder;

@JsonbPropertyOrder({
        "TYPEKEY",
        "passKey",
        "avaliable"
})

public class Key {
    private final String TYPEKEY;
    private boolean avaliable;
    private String passKey;
    public Key(String typeKey,String passKey){
        this(typeKey,passKey,false);
    }

    @JsonbCreator
    public Key(@JsonbProperty("TYPEKEY") String typeKey,
                          @JsonbProperty("passKey") String passKey,
                          @JsonbProperty("avaliable") boolean avaliable)
                          {
        this.TYPEKEY = typeKey;
        this.passKey = passKey;
        this.avaliable = avaliable;
    }
    public void setPassKey(String passKey) {
        this.passKey = passKey;
    }
    public void setAvaliable(boolean avaliable) {
        this.avaliable = avaliable;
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
}
