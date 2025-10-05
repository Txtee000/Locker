package ku.cs.models;

public class SelectedRequest {
    private static SelectedRequest selectRequest;
    private Request request;
    private Key key;


    private SelectedRequest() {}
    public static SelectedRequest getSelectRequest() {
        if (selectRequest == null) {
            selectRequest = new SelectedRequest();
        }
        return selectRequest;
    }

    public void setRequest(Request request) {
        this.request = request;
    }
    public Request getRequest() {
        return request;
    }
    public void setKey(Key key) {
        this.key = key;
    }
    public Key getKey() {
        return key;
    }
}
