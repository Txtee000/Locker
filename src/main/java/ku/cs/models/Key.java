package ku.cs.models;

public class Key {
    private final String TYPEKEY;
    private boolean avaliable;
    private String passKey;
    public Key(String typeKey,String passKey){
        this.TYPEKEY = typeKey;
        this.passKey = passKey;
        avaliable = false;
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
