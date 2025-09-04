package ku.cs.models;

public class Setting {
    private String username;
    private int fontSize;
    private String fontSytle;
    private static final String fontPath="";
    private String theme;
    private static final String themePath="";
    public Setting(String username){
        this.username = username;
        fontSize=20;
        theme="default";
        fontSytle="default";
    }

    public void setFontSize(int fontSize) {
        this.fontSize = fontSize;
    }

    public void setFontStyle(String fontSytle) {
        this.fontSytle = fontSytle;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public void changeToDefault(){
       fontSize=20;
       theme="default";
       fontSytle="default";
    }

}
